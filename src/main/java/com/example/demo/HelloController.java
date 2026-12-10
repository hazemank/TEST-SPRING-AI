package com.example.demo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoint simple, sans IA : sert a verifier que l'API et Swagger fonctionnent.
 */
@RestController
@RequestMapping("/api")
@Tag(name = "Hello", description = "Endpoint de test, sans IA")
public class HelloController {

    @Operation(summary = "Dit bonjour")
    @GetMapping("/hello")
    public String hello(
            @Parameter(description = "Ton prenom", example = "Hazem")
            @RequestParam(defaultValue = "le monde") String nom) {
        return "Bonjour " + nom + " !";
    }
}
