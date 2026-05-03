package com.universidad.mslibros.controller;

import com.universidad.mslibros.dto.LibroRequestDTO;
import com.universidad.mslibros.dto.LibroResponseDTO;
import com.universidad.mslibros.service.LibroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ═══════════════════════════════════════════════════
// CLASE 4 · ms-libros · LibroController.java
// El Controller solo conoce DTOs. El manejo de todos
// los errores está delegado a GlobalExceptionHandler:
//
//   @Valid falla            → 400 { "campo": "msg" }
//   categoriaId no existe  → 400 { "error": "msg" }
//   ms-categorias apagado  → 400 { "error": "msg" }
//   id no encontrado       → 404 (manejado con orElse)
// ═══════════════════════════════════════════════════

@RestController
@RequestMapping("/api/libros")
@RequiredArgsConstructor
public class LibroController {

    private final LibroService libroService;

    // GET http://localhost:8082/api/libros → 200 OK
    @GetMapping
    public ResponseEntity<List<LibroResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(libroService.obtenerTodos());
    }

    // GET http://localhost:8082/api/libros/{id} → 200 OK o 404
    @GetMapping("/{id}")
    public ResponseEntity<LibroResponseDTO> obtenerPorId(@PathVariable Long id) {
        return libroService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET http://localhost:8082/api/libros/categoria/1
    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<List<LibroResponseDTO>> obtenerPorCategoria(
            @PathVariable Long categoriaId) {
        return ResponseEntity.ok(libroService.obtenerPorCategoria(categoriaId));
    }

    // POST http://localhost:8082/api/libros → 201 Created
    @PostMapping
    public ResponseEntity<LibroResponseDTO>crear(
            @Valid @RequestBody LibroRequestDTO dto) {
        return ResponseEntity.status(201).body(libroService.guardar(dto));
    }

    // PUT http://localhost:8082/api/libros/{id} → 200 OK o 404
    @PutMapping("/{id}")
    public ResponseEntity<LibroResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody LibroRequestDTO dto) {
        return libroService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE http://localhost:8082/api/libros/{id} → 204 No Content o 404
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (libroService.obtenerPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
