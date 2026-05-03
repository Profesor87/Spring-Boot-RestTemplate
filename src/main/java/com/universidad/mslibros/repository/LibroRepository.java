package com.universidad.mslibros.repository;

import com.universidad.mslibros.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// ═══════════════════════════════════════════════════
// CLASE 4 · ms-libros · LibroRepository.java
//
// Más simple que en Clase 2: en microservicios cada
// servicio tiene responsabilidades más acotadas.
// Las búsquedas complejas se pueden agregar después.
// ═══════════════════════════════════════════════════

public interface LibroRepository extends JpaRepository<Libro, Long> {

    // Query Method: busca todos los libros de una categoría.
    // Recordar: categoriaId es un Long normal en la entidad,
    // no un objeto Categoria. Spring genera:
    // SELECT * FROM libros WHERE categoria_id = ?
    List<Libro> findByCategoriaId(Long categoriaId);
}
