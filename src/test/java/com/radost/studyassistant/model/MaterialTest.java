package com.radost.studyassistant.model;

import com.radost.studyassistant.model.entity.Material;
import com.radost.studyassistant.model.entity.Role;
import com.radost.studyassistant.model.entity.User;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MaterialTest {

    private final User owner = new User("manaba", "hash", "m@test.io", Role.USER);

    @Test
    void testValidMaterialKeepsItsValues() {
        Material material = new Material(owner, "Java basics", "text");

        assertThat(material.getOwner()).isSameAs(owner);
        assertThat(material.getTitle()).isEqualTo("Java basics");
        assertThat(material.getContent()).isEqualTo("text");
    }

    @Test
    void testMissingOwnerIsRejected() {
        assertThatThrownBy(() -> new Material(null, "Java basics", "text"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void testBlankTitleIsRejected() {
        assertThatThrownBy(() -> new Material(owner, " ", "text"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void testBlankContentIsRejected() {
        assertThatThrownBy(() -> new Material(owner, "Java basics", ""))
                .isInstanceOf(IllegalArgumentException.class);
    }
}