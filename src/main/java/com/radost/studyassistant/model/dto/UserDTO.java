package com.radost.studyassistant.model.dto;

import com.radost.studyassistant.model.entity.Role;

public record UserDTO(Long id, String username, String email, Role role) {
}
