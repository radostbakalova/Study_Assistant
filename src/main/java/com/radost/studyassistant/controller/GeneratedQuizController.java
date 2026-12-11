package com.radost.studyassistant.controller;

import com.radost.studyassistant.model.dto.GeneratedQuizDTO;
import com.radost.studyassistant.model.dto.QuizResultDTO;
import com.radost.studyassistant.model.request.GenerateQuizRequest;
import com.radost.studyassistant.model.request.SubmitQuizRequest;
import com.radost.studyassistant.service.GeneratedQuizService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/{userId}")
@Validated
public class GeneratedQuizController {

    private final GeneratedQuizService quizService;

    public GeneratedQuizController(GeneratedQuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping("/materials/{materialId}/quiz")
    public ResponseEntity<GeneratedQuizDTO> generate(@PathVariable @Positive Long userId,
                                                     @PathVariable @Positive Long materialId,
                                                     @Valid @RequestBody GenerateQuizRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(quizService.generate(userId, materialId, request));
    }

    @PostMapping("/quizzes/{quizId}/submit")
    public ResponseEntity<QuizResultDTO> submit(@PathVariable @Positive Long userId,
                                                @PathVariable String quizId,
                                                @Valid @RequestBody SubmitQuizRequest request) {
        return ResponseEntity.ok(quizService.submit(userId, quizId, request));
    }
}
