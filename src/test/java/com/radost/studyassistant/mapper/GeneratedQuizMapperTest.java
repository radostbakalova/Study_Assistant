package com.radost.studyassistant.mapper;

import com.radost.studyassistant.model.dto.GeneratedQuizDTO;
import com.radost.studyassistant.model.dto.QuizResultDTO;
import com.radost.studyassistant.model.entity.GeneratedQuestion;
import com.radost.studyassistant.model.entity.GeneratedQuiz;
import com.radost.studyassistant.model.entity.Progress;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class GeneratedQuizMapperTest {

    private final GeneratedQuizMapper mapper = new GeneratedQuizMapper();

    @Test
    void testToDTOKeepsTheQuestionsButDropsTheCorrectAnswer() {
        GeneratedQuiz quiz = new GeneratedQuiz("quiz-1", 1L, 5L, List.of(
                new GeneratedQuestion(0, "Q0", List.of("a", "b", "c", "d"), 2)), Instant.now());

        GeneratedQuizDTO dto = mapper.toDTO(quiz, "Java basics");

        assertThat(dto.quizId()).isEqualTo("quiz-1");
        assertThat(dto.topic()).isEqualTo("Java basics");
        assertThat(dto.questions()).hasSize(1);
        assertThat(dto.questions().get(0).id()).isZero();
        assertThat(dto.questions().get(0).text()).isEqualTo("Q0");
        assertThat(dto.questions().get(0).options()).containsExactly("a", "b", "c", "d");
    }

    @Test
    void testToResultDTOTakesTheBestScoreFromTheProgress() {
        Progress progress = new Progress();
        progress.setBestScore(90);

        QuizResultDTO dto = mapper.toResultDTO(3, 4, 75, 50, progress);

        assertThat(dto).isEqualTo(new QuizResultDTO(3, 4, 75, 50, 90));
    }

    @Test
    void testToResultDTOAllowsNoPreviousScoreOnTheFirstAttempt() {
        Progress progress = new Progress();
        progress.setBestScore(100);

        assertThat(mapper.toResultDTO(1, 1, 100, null, progress)
                .previousScore()).isNull();
    }
}
