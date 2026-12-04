package com.radost.studyassistant.model.entity;

import java.time.Instant;
import java.util.List;

public record GeneratedQuiz(String id, Long userId, Long materialId,
                            List<GeneratedQuestion> questions, Instant createdAt) {
}
