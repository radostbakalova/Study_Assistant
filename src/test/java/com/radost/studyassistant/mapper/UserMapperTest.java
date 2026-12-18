package com.radost.studyassistant.mapper;

import com.radost.studyassistant.model.dto.UserDTO;
import com.radost.studyassistant.model.entity.Role;
import com.radost.studyassistant.model.entity.User;
import com.radost.studyassistant.model.request.CreateUserRequest;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserMapperTest {

    private final UserMapper mapper = new UserMapper();

    @Test
    void testToDTOCopiesThePublicFieldsAndNeverThePassword() {
        User user = new User("radost", "secret-hash", "r@test.io", Role.USER);
        user.setId(7L);

        UserDTO dto = mapper.toDTO(user);

        assertThat(dto).isEqualTo(new UserDTO(7L, "radost", "r@test.io", Role.USER));
    }

    @Test
    void testToEntityUsesTheGivenPasswordValueAndRole() {
        CreateUserRequest request = new CreateUserRequest("radost", "rawpass123",
                "r@test.io");

        User user = mapper.toEntity(request, "the-hash", Role.ADMIN);

        assertThat(user.getUsername()).isEqualTo("radost");
        assertThat(user.getEmail()).isEqualTo("r@test.io");
        assertThat(user.getPasswordHash()).isEqualTo("the-hash");
        assertThat(user.getRole()).isEqualTo(Role.ADMIN);
    }
}
