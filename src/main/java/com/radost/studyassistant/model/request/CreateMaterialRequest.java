package com.radost.studyassistant.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateMaterialRequest(@NotBlank @Size(max = 200) String title,
                                    @NotBlank @Size(max = 5000) String content) {
}
