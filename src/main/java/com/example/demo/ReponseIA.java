package com.example.demo;

/**
 * Reponse JSON renvoyee par /api/ai/chat.
 * Swagger affiche automatiquement ce schema dans la doc OpenAPI.
 */
public record ReponseIA(String question, String reponse) {
}
