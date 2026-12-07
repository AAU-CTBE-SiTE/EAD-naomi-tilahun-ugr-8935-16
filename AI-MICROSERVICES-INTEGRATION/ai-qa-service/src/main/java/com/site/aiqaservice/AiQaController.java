package com.site.aiqaservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AiQaController {

    private final AiQaService aiQaService;

    public AiQaController(AiQaService aiQaService) {
        this.aiQaService = aiQaService;
    }

    @PostMapping("/ask")
    public ResponseEntity<AiResponse> askQuestion(
            @RequestBody AiRequest request) {

        if (request.getQuestion() == null ||
                request.getQuestion().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        String answer = aiQaService.answerQuestion(
                request.getQuestion()
        );

        AiResponse response = new AiResponse(
                request.getQuestion(),
                answer
        );

        return ResponseEntity.ok(response);
    }
}