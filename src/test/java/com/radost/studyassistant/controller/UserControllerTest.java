package com.radost.studyassistant.controller;

import com.radost.studyassistant.model.dto.UserDTO;
import com.radost.studyassistant.model.entity.Role;
import com.radost.studyassistant.model.request.CreateUserRequest;
import com.radost.studyassistant.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock UserService userService;
    private UserController controller;

    @BeforeEach
    void setUp() {
        controller = new UserController(userService);
    }

    @Test
    void testCreateReturns201WithTheCreatedUser() {
        CreateUserRequest request = new CreateUserRequest("radost", "secret123", "r@test.io");
        UserDTO created = new UserDTO(1L, "radost", "r@test.io", Role.USER);
        when(userService.create(request)).thenReturn(created);

        ResponseEntity<UserDTO> response = controller.create(request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isEqualTo(created);
    }

    @Test
    void testGetReturnsTheUserFromTheService() {
        UserDTO user = new UserDTO(1L, "radost", "r@test.io", Role.USER);
        when(userService.get(1L)).thenReturn(user);

        assertThat(controller.get(1L)).isEqualTo(user);
    }

    @Test
    void testListReturnsEveryUserFromTheService() {
        List<UserDTO> users = List.of(new UserDTO(1L, "kaicho", "k@test.io", Role.USER),
                new UserDTO(2L, "niki", "n@test.io", Role.ADMIN));
        when(userService.list()).thenReturn(users);

        assertThat(controller.list()).isEqualTo(users);
    }

    @Test
    void testDeleteAsksTheServiceToDeleteThatUser() {
        controller.delete(5L);

        verify(userService).delete(5L);
    }
}
