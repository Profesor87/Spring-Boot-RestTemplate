package com.universidad.mslibros.service;

import com.universidad.mslibros.dto.LibroRequestDTO;
import com.universidad.mslibros.dto.LibroResponseDTO;
import com.universidad.mslibros.model.Libro;
import com.universidad.mslibros.repository.LibroRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// ═══════════════════════════════════════════════════
// CLASE 4 · ms-libros · LibroService.java
// Sin cambios de lógica respecto a la versión anterior.
// Los RuntimeException que lanza este Service son
// capturados por GlobalExceptionHandler → 400.
// ═══════════════════════════════════════════════════

@Slf4j
@Service
@RequiredArgsConstructor
public class LibroService {

    @Autowired
    LibroRepository libroRepository;
    @Autowired
    RestTemplate restTemplate;

    @Value("${ms.categorias.url}")
    private String categoriasUrl;


    // ── MAPEO PRIVADO ────────────────────────────────
    private LibroResponseDTO mapToDTO(Libro libro) {
        return new LibroResponseDTO(
                libro.getId(),
                libro.getTitulo(),
                libro.getIsbn(),
                libro.getPrecio(),
                libro.getCategoriaId()
        );
    }

    // ── VALIDAR CATEGORÍA VÍA HTTP ───────────────────
    // Llama a ms-categorias GET /api/categorias/{id}.
    // Si no existe o ms-categorias está apagado lanza
    // RuntimeException → GlobalExceptionHandler → 400.
    private void validarCategoria(Long categoriaId) {
        String url = categoriasUrl + "/api/categorias/" + categoriaId;
        try {
            ResponseEntity<String> respuesta = restTemplate.getForEntity(url, String.class);
            log.info(">>> Categoría {} validada correctamente.", categoriaId);

        } catch (HttpClientErrorException.NotFound e) {
            // ms-categorias respondió 404
            throw new RuntimeException(
                    "La categoría con id " + categoriaId + " no existe en ms-categorias.");

        } catch (ResourceAccessException e) {
            // ms-categorias está apagado o no alcanzable
            throw new RuntimeException(
                    "No se puede conectar con ms-categorias en " + categoriasUrl + ". " +
                    "Verifica que esté corriendo en el puerto 8081.");
        }
    }

    // ── CRUD ─────────────────────────────────────────
    public List<LibroResponseDTO> obtenerTodos() {
        return libroRepository.findAll().stream()
                .map(this::mapToDTO).collect(Collectors.toList());
    }

    public Optional<LibroResponseDTO> obtenerPorId(Long id) {
        return libroRepository.findById(id).map(this::mapToDTO);
    }

    public List<LibroResponseDTO> obtenerPorCategoria(Long categoriaId) {
        return libroRepository.findByCategoriaId(categoriaId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public LibroResponseDTO guardar(LibroRequestDTO dto) {
        validarCategoria(dto.getCategoriaId());
        Libro libro = new Libro(null, dto.getTitulo(), dto.getIsbn(),
                dto.getPrecio(), dto.getCategoriaId());
        return mapToDTO(libroRepository.save(libro));
    }

    public Optional<LibroResponseDTO> actualizar(Long id, LibroRequestDTO dto) {
        return libroRepository.findById(id).map(existente -> {
            validarCategoria(dto.getCategoriaId());
            existente.setTitulo(dto.getTitulo());
            existente.setIsbn(dto.getIsbn());
            existente.setPrecio(dto.getPrecio());
            existente.setCategoriaId(dto.getCategoriaId());
            return mapToDTO(libroRepository.save(existente));
        });
    }

    public void eliminar(Long id) {
        libroRepository.deleteById(id);
    }
}
