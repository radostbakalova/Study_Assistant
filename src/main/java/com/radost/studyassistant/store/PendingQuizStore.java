package com.radost.studyassistant.store;

import com.radost.studyassistant.model.entity.GeneratedQuiz;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PendingQuizStore {

    private static final Duration TTL = Duration.ofHours(1);
    private final Map<String, GeneratedQuiz> quizzes = new ConcurrentHashMap<>();

    public void save(GeneratedQuiz quiz) {
        quizzes.values().removeIf(q -> q.createdAt().plus(TTL).isBefore(Instant.now()));
        quizzes.put(quiz.id(), quiz);
    }

    public Optional<GeneratedQuiz> take(String id, Long userId) {
        GeneratedQuiz quiz = quizzes.get(id);
        if (quiz == null || !quiz.userId().equals(userId) || isExpired(quiz)) {
            return Optional.empty();
        }
        return quizzes.remove(id, quiz) ? Optional.of(quiz) : Optional.empty();
    }

    private boolean isExpired(GeneratedQuiz quiz) {
        return quiz.createdAt().plus(TTL).isBefore(Instant.now());
    }

    public void remove(String id) {
        quizzes.remove(id);
    }
}
