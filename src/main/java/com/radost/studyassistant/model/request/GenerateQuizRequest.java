package com.radost.studyassistant.model.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record GenerateQuizRequest(@NotNull @Min(1) @Max(10) Integer numberOfQuestions) {
}
