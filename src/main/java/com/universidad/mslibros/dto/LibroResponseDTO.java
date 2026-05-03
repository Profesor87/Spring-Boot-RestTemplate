package com.universidad.mslibros.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// ═══════════════════════════════════════════════════
// CLASE 4 · ms-libros · LibroResponseDTO.java
// Lo que el servidor devuelve al cliente.
//
// DIFERENCIA VS CLASE 3:
//   En Clase 3 devolvíamos "categoriaNombre" porque
//   teníamos acceso directo a la entidad Categoria
//   (mismo proyecto, mismo JPA).
//
//   En Clase 4, ms-libros NO tiene la entidad Categoria
//   en su BD. Solo guarda el categoriaId. Para mostrar
//   el nombre habría que hacer otra llamada HTTP a
//   ms-categorias, lo que añade complejidad.
//
//   Decisión didáctica: devolvemos categoriaId.
//   En proyectos reales se podría enriquecer el DTO
//   con una llamada adicional o usar un API Gateway.
// ═══════════════════════════════════════════════════

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LibroResponseDTO {

    private Long id;
    private String titulo;
    private String isbn;
    private Double precio;

    // Devuelve el id de la categoría (vive en ms-categorias).
    // El cliente puede consultar GET /api/categorias/{id}
    // en ms-categorias si necesita el nombre completo.
    private Long categoriaId;
}
