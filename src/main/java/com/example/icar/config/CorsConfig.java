package com.example.icar.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // wszystkie endpointy
                .allowedOriginPatterns(
                        "http://localhost:8888",
                        "http://localhost:5500",
                        "http://127.0.0.1:5500"
                )
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // preflight
                .allowedHeaders("*")   // zezwala Authorization
                .exposedHeaders("Authorization") // JS może odczytać
                .allowCredentials(true);
    }
}
