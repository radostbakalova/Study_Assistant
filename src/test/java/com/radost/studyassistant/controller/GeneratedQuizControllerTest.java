package com.radost.studyassistant.controller;

import com.radost.studyassistant.model.dto.GeneratedQuestionDTO;
import com.radost.studyassistant.model.dto.GeneratedQuizDTO;
import com.radost.studyassistant.model.dto.QuizResultDTO;
import com.radost.studyassistant.model.request.GenerateQuizRequest;
import com.radost.studyassistant.model.request.SubmitQuizRequest;
import com.radost.studyassistant.service.GeneratedQuizService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GeneratedQuizControllerTest {

    private static final Long USER = 1L;
    private static final Long MATERIAL = 10L;

    @Mock
    GeneratedQuizService quizService;
    private GeneratedQuizController controller;

    @BeforeEach
    void setUp() {
        controller = new GeneratedQuizController(quizService);
    }

    @Test
    void testGenerateReturns201WithTheQuiz() {
        GenerateQuizRequest request = new GenerateQuizRequest(3);
        GeneratedQuizDTO quiz = new GeneratedQuizDTO("quiz-1", "Java",
                List.of(new GeneratedQuestionDTO(0, "Q0", List.of("a", "b", "c", "d"))));
        when(quizService.generate(USER, MATERIAL, request)).thenReturn(quiz);

        ResponseEntity<GeneratedQuizDTO> response = controller.generate(USER, MATERIAL, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isEqualTo(quiz);
    }

    @Test
    void testSubmitReturns200WithTheResult() {
        SubmitQuizRequest request = new SubmitQuizRequest(Map.of(0, 1));
        QuizResultDTO result = new QuizResultDTO(1, 1, 100, null, 100);
        when(quizService.submit(USER, "quiz-1", request)).thenReturn(result);

        ResponseEntity<QuizResultDTO> response = controller.submit(USER, "quiz-1", request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(result);
    }
}
