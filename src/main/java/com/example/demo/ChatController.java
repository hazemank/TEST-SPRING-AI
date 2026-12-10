package com.example.demo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoint qui pose une question a un modele d'IA via Spring AI.
 */
@RestController
@RequestMapping("/api/ai")
@Tag(name = "IA", description = "Questions au modele d'IA (Spring AI)")
public class ChatController {

    private final ChatClient chatClient;

    // Spring AI fournit le ChatClient.Builder, deja configure pour Ollama
    // (le code serait identique avec OpenAI, Claude, Mistral...)
    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("Tu es un assistant qui repond en francais, de facon concise.")
                .build();
    }

    @Operation(summary = "Pose une question au modele d'IA")
    @GetMapping("/chat")
    public ReponseIA chat(
            @Parameter(description = "La question a poser", example = "C'est quoi Spring AI ?")
            @RequestParam String question) {

        String reponse = chatClient.prompt()
                .user(question)
                .call()
                .content();

        return new ReponseIA(question, reponse);
    }

    // Si l'appel a l'IA echoue (Ollama arrete, modele absent...), on renvoie un message clair
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> erreurIA(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of(
                "erreur", "L'appel au modele d'IA a echoue",
                "detail", String.valueOf(e.getMessage()),
                "astuce", "Verifie qu'Ollama est lance et que le modele est telecharge : ollama pull llama3.2"));
    }
}
