package com.radost.studyassistant.model.dto;

public record QuizResultDTO(int correct, int total, int score,
                            Integer previousScore, int bestScore) {}
