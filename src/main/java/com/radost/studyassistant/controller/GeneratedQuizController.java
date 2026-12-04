package com.radost.studyassistant.controller;

import com.radost.studyassistant.model.dto.GeneratedQuizDTO;
import com.radost.studyassistant.model.dto.QuizResultDTO;
import com.radost.studyassistant.model.dto.SubmitQuizRequest;
import com.radost.studyassistant.service.GeneratedQuizService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/{userId}")
public class GeneratedQuizController {

    private final GeneratedQuizService quizService;

    public GeneratedQuizController(GeneratedQuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping("/materials/{materialId}/quiz")
    public ResponseEntity<GeneratedQuizDTO> generate(@PathVariable Long userId,
                                                     @PathVariable Long materialId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(quizService.generate(userId, materialId));
    }

    @PostMapping("/quizzes/{quizId}/submit")
    public ResponseEntity<QuizResultDTO> submit(@PathVariable Long userId,
                                                @PathVariable String quizId,
                                                @Valid @RequestBody SubmitQuizRequest request) {
        return ResponseEntity.ok(quizService.submit(userId, quizId, request));
    }
}
