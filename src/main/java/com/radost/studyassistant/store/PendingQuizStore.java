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

    public Optional<GeneratedQuiz> find(String id) {
        return Optional.ofNullable(quizzes.get(id))
                .filter(q -> q.createdAt().plus(TTL).isAfter(Instant.now()));
    }

    public void remove(String id) {
        quizzes.remove(id);
    }
}
