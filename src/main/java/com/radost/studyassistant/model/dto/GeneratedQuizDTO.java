package com.radost.studyassistant.model.dto;

import java.util.List;

public record GeneratedQuizDTO(String quizId, String topic, List<GeneratedQuestionDTO> questions) {}
