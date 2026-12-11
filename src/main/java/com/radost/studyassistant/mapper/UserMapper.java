package com.radost.studyassistant.mapper;

import com.radost.studyassistant.model.request.CreateUserRequest;
import com.radost.studyassistant.model.dto.UserDTO;
import com.radost.studyassistant.model.entity.Role;
import com.radost.studyassistant.model.entity.User;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDTO toDTO(@NonNull User user) {
        return new UserDTO(user.getId(), user.getUsername(), user.getEmail(), user.getRole());
    }

    public User toEntity(CreateUserRequest request, String passwordHash, Role role) {
        return new User(request.username(), passwordHash, request.email(), role);
    }
}
