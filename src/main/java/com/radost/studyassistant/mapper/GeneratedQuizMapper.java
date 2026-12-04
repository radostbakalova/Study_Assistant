package com.radost.studyassistant.mapper;

import com.radost.studyassistant.model.dto.GeneratedQuestionDTO;
import com.radost.studyassistant.model.dto.GeneratedQuizDTO;
import com.radost.studyassistant.model.dto.QuizResultDTO;
import com.radost.studyassistant.model.entity.GeneratedQuiz;
import com.radost.studyassistant.model.entity.Progress;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GeneratedQuizMapper {

    public GeneratedQuizDTO toDTO(GeneratedQuiz quiz, String topic) {
        List<GeneratedQuestionDTO> questions = quiz.questions().stream()
                .map(q -> new GeneratedQuestionDTO(q.id(), q.text(), q.options()))
                .toList();
        return new GeneratedQuizDTO(quiz.id(), topic, questions);
    }

    public QuizResultDTO toResultDTO(int correct, int total, int score,
                                     Integer previousScore, Progress progress) {
        return new QuizResultDTO(correct, total, score, previousScore, progress.getBestScore());
    }
}
