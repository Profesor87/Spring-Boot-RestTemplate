package com.universidad.mslibros.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// ═══════════════════════════════════════════════════
// CLASE 4 · ms-libros · Libro.java
// Sin anotaciones de Validation: la entidad no recibe
// datos del cliente. Las validaciones viven en
// LibroRequestDTO. Las restricciones @Column son
// del esquema de BD y se mantienen.
// ═══════════════════════════════════════════════════

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false, unique = true, length = 20)
    private String isbn;

    @Column(nullable = false, precision = 10)
    private Double precio;

    // Sin @ManyToOne: Categoria vive en otra BD.
    // Solo guardamos el id como referencia lógica.
    @Column(name = "categoria_id", nullable = false)
    private Long categoriaId;
}
