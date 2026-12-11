package com.radost.studyassistant.model.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(@NotBlank @Size(max = 50) String username,
                                @NotBlank @Size(min = 8, max = 50) String password,
                                @Email @NotBlank @Size(max = 50) String email) {
}
