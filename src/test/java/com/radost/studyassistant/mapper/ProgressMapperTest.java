package com.radost.studyassistant.mapper;

import com.radost.studyassistant.model.dto.ProgressDTO;
import com.radost.studyassistant.model.entity.Material;
import com.radost.studyassistant.model.entity.Progress;
import com.radost.studyassistant.model.entity.Role;
import com.radost.studyassistant.model.entity.User;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProgressMapperTest {

    private final ProgressMapper mapper = new ProgressMapper();

    private Material material() {
        Material material = new Material(new User("nasko", "hash",
                "nasko@test.io", Role.USER), "OOP basics", "text");
        material.setId(5L);
        return material;
    }

    @Test
    void testToDTOTakesTheTopicFromTheMaterialTitle() {
        Progress progress = new Progress(material());
        progress.recordResult(60);
        progress.recordResult(40);

        ProgressDTO dto = mapper.toDTO(progress);

        assertThat(dto).isEqualTo(new ProgressDTO(5L, "OOP basics",
                40, 60, 2));
    }

    @Test
    void testBrandNewProgressHasNoScoresYet() {
        ProgressDTO dto = mapper.toDTO(new Progress(material()));

        assertThat(dto.lastScore()).isNull();
        assertThat(dto.bestScore()).isNull();
        assertThat(dto.attempts()).isZero();
    }
}
