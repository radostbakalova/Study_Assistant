package com.radost.studyassistant.model.dto;

import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record SubmitQuizRequest(@NotNull Map<Integer, Integer> answers) {}
