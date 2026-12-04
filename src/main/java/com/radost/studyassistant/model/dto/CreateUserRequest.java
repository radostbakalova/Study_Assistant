package com.radost.studyassistant.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(@NotBlank String username,
                                @NotBlank @Size(min = 8, max = 50) String password,
                                @Email @NotBlank String email) {
}
