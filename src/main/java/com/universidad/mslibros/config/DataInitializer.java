package com.universidad.mslibros.config;

import com.universidad.mslibros.model.Libro;
import com.universidad.mslibros.repository.LibroRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// ═══════════════════════════════════════════════════
// CLASE 4 · ms-libros · DataInitializer.java
//
// Misma estrategia de inserción única: solo actúa
// si la tabla libros está vacía.
//
// NOTA IMPORTANTE: este DataInitializer NO valida
// la categoría contra ms-categorias (no usa RestTemplate).
// ¿Por qué? Porque al arrancar ambos servicios al mismo
// tiempo, ms-categorias podría no estar listo todavía.
// La validación HTTP solo ocurre en el flujo normal
// de la API (cuando el usuario hace POST).
//
// Para clase: arranca ms-categorias primero, luego
// ms-libros. Los datos iniciales usan categoriaId=1
// y categoriaId=2, que coinciden con los insertados
// por el DataInitializer de ms-categorias.
// ═══════════════════════════════════════════════════

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final LibroRepository libroRepository;

    @Override
    public void run(String... args) {
        if (libroRepository.count() > 0) {
            log.info(">>> ms-libros: BD ya tiene datos, se omite la carga inicial.");
            return;
        }

        // categoriaId=1 → "Programación" en ms-categorias
        // categoriaId=2 → "Bases de Datos" en ms-categorias
        libroRepository.save(new Libro(null, "Clean Code",            "978-01", 45.99, 1L));
        libroRepository.save(new Libro(null, "Spring Boot in Action", "978-02", 52.00, 1L));
        libroRepository.save(new Libro(null, "MySQL Avanzado",        "978-03", 38.50, 2L));
        libroRepository.save(new Libro(null, "NoSQL Distilled",       "978-04", 29.99, 2L));

        log.info(">>> ms-libros: {} libros insertados.", libroRepository.count());
    }
}
