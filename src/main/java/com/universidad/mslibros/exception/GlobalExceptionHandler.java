package com.universidad.mslibros.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

// ═══════════════════════════════════════════════════
// CLASE 4 · ms-libros · GlobalExceptionHandler.java
//
// Maneja dos tipos de error en este microservicio:
//
//   1. Validación del DTO (@Valid falla):
//      → 400 Bad Request con { "campo": "mensaje" }
//
//   2. RuntimeException del Service:
//      Puede ser "Categoría no encontrada con id: X"
//      (cuando el categoriaId no existe en ms-categorias)
//      o "No se puede conectar con ms-categorias"
//      (cuando ms-categorias está apagado).
//      → 400 Bad Request con { "error": "mensaje" }
//
// Decisión sobre el código HTTP del error de conexión:
//   Técnicamente un fallo de conexión podría ser 503
//   (Service Unavailable). Para mantener la simplicidad
//   en clase usamos 400 para todos los RuntimeException.
//   En producción se distinguiría por tipo de excepción.
// ═══════════════════════════════════════════════════

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException ex) {

        Map<String, String> errores = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
            errores.put(error.getField(), error.getDefaultMessage())
        );
        return ResponseEntity.badRequest().body(errores);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(
            RuntimeException ex) {

        Map<String, String> error = new LinkedHashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.badRequest().body(error);
    }
}
