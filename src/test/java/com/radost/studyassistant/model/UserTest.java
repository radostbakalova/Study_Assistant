package com.radost.studyassistant.model;

import com.radost.studyassistant.model.entity.Role;
import com.radost.studyassistant.model.entity.User;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class UserTest {

    @Test
    void testValidUserKeepsItsValues() {
        User user = new User("radost", "hash", "r@test.io", Role.USER);

        assertThat(user.getUsername()).isEqualTo("radost");
        assertThat(user.getPasswordHash()).isEqualTo("hash");
        assertThat(user.getEmail()).isEqualTo("r@test.io");
        assertThat(user.getRole()).isEqualTo(Role.USER);
    }

    @Test
    void testBlankUsernameIsRejected() {
        assertThatThrownBy(() -> new User("  ", "hash", "r@test.io", Role.USER))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void testBlankPasswordIsRejected() {
        assertThatThrownBy(() -> new User("radost", "", "r@test.io", Role.USER))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void testMissingEmailIsRejected() {
        assertThatThrownBy(() -> new User("radost", "hash", null, Role.USER))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void testMissingRoleIsRejected() {
        assertThatThrownBy(() -> new User("radost", "hash", "r@test.io", null))
                .isInstanceOf(NullPointerException.class);
    }
}
