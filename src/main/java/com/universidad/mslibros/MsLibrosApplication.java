package com.universidad.mslibros;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// ═══════════════════════════════════════════════════
// CLASE 4 · MsLibrosApplication.java
// Punto de entrada del microservicio de Libros.
// Corre en su propio proceso JVM, puerto 8082.
// ═══════════════════════════════════════════════════

@SpringBootApplication
public class MsLibrosApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsLibrosApplication.class, args);
    }
}
