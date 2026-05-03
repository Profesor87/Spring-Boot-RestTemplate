package com.universidad.mslibros.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

// ═══════════════════════════════════════════════════
// CLASE 4 · ms-libros · AppConfig.java  ← ARCHIVO NUEVO
//
// Registra RestTemplate como un Bean de Spring.
//
// ¿Qué es RestTemplate?
//   Cliente HTTP de Spring que permite hacer peticiones
//   GET, POST, PUT, DELETE a otros servicios REST.
//   ms-libros lo usa para consultar ms-categorias
//   antes de guardar un libro.
//
// ¿Por qué declararlo como @Bean?
//   Para poder inyectarlo con @RequiredArgsConstructor
//   en LibroService, igual que un Repository o Service.
//   Si no lo declaramos como @Bean, Spring no sabe
//   cómo crearlo y lanza NoSuchBeanDefinitionException.
// ═══════════════════════════════════════════════════

@Configuration
public class AppConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
