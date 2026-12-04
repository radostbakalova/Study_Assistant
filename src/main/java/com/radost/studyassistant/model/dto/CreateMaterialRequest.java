package com.radost.studyassistant.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateMaterialRequest(@NotBlank String title,
                                    @NotBlank @Size(max = 4000) String content) {
}
