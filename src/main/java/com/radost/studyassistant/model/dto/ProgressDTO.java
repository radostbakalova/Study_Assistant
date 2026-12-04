package com.radost.studyassistant.model.dto;

public record ProgressDTO(Long materialId, String topic,
                          Integer lastScore, Integer bestScore, int attempts) {}
