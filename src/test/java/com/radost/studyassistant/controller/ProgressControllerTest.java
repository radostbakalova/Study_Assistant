package com.radost.studyassistant.controller;

import com.radost.studyassistant.model.dto.ProgressDTO;
import com.radost.studyassistant.service.ProgressService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProgressControllerTest {

    private static final Long USER = 1L;
    private static final Long MATERIAL = 10L;

    @Mock ProgressService progressService;
    private ProgressController controller;

    @BeforeEach
    void setUp() {
        controller = new ProgressController(progressService);
    }

    @Test
    void testGetAllReturnsTheProgressOfTheUser() {
        List<ProgressDTO> all = List.of(new ProgressDTO(MATERIAL, "Proba1", 80,
                90, 3));
        when(progressService.getAll(USER)).thenReturn(all);

        assertThat(controller.getAll(USER)).isEqualTo(all);
    }

    @Test
    void testGetReturnsTheProgressOfOneMaterial() {
        ProgressDTO progress = new ProgressDTO(MATERIAL, "Proba2", 80, 90, 3);
        when(progressService.get(USER, MATERIAL)).thenReturn(progress);

        assertThat(controller.get(USER, MATERIAL)).isEqualTo(progress);
    }
}