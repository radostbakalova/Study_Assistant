package com.radost.studyassistant.mapper;

import com.radost.studyassistant.model.dto.MaterialDTO;
import com.radost.studyassistant.model.entity.Material;
import com.radost.studyassistant.model.entity.Role;
import com.radost.studyassistant.model.entity.User;
import com.radost.studyassistant.model.request.CreateMaterialRequest;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;

class MaterialMapperTest {

    private final MaterialMapper mapper = new MaterialMapper();

    private User owner() {
        User owner = new User("nazaret", "hash", "nazaret@test.io", Role.USER);
        owner.setId(3L);
        return owner;
    }

    @Test
    void testToDTOContainsTheOwnerIdAndTheVersion() {
        Material material = new Material(owner(), "OOP basics", "Classes and objects");
        material.setId(10L);
        ReflectionTestUtils.setField(material, "version", 4L);

        MaterialDTO dto = mapper.toDTO(material);

        assertThat(dto).isEqualTo(new MaterialDTO(10L, 3L, "OOP basics",
                "Classes and objects", 4L));
    }

    @Test
    void testToEntityBuildsAMaterialForTheGivenOwner() {
        User owner = owner();

        Material material = mapper.toEntity(new CreateMaterialRequest("OOP basics", "text"), owner);

        assertThat(material.getOwner()).isSameAs(owner);
        assertThat(material.getTitle()).isEqualTo("OOP basics");
        assertThat(material.getContent()).isEqualTo("text");
    }
}
