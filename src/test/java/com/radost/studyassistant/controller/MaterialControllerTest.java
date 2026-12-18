package com.radost.studyassistant.controller;

import com.radost.studyassistant.model.dto.MaterialDTO;
import com.radost.studyassistant.model.request.CreateMaterialRequest;
import com.radost.studyassistant.model.request.UpdateMaterialRequest;
import com.radost.studyassistant.service.MaterialService;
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
class MaterialControllerTest {

    private static final Long USER = 1L;
    private static final Long MATERIAL = 10L;

    @Mock MaterialService materialService;
    private MaterialController controller;

    @BeforeEach
    void setUp() {
        controller = new MaterialController(materialService);
    }

    private MaterialDTO dto() {
        return new MaterialDTO(MATERIAL, USER, "Java", "text", 0L);
    }

    @Test
    void testCreateReturns201WithTheCreatedMaterial() {
        CreateMaterialRequest request = new CreateMaterialRequest("Java", "text");
        when(materialService.create(request, USER)).thenReturn(dto());

        ResponseEntity<MaterialDTO> response = controller.create(USER, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isEqualTo(dto());
    }

    @Test
    void testGetAllReturnsTheMaterialsOfTheUser() {
        when(materialService.getAll(USER)).thenReturn(List.of(dto()));

        assertThat(controller.getAll(USER)).containsExactly(dto());
    }

    @Test
    void testGetByIdPassesTheMaterialIdFirstAndTheUserIdSecond() {
        when(materialService.getById(MATERIAL, USER)).thenReturn(dto());

        assertThat(controller.getById(USER, MATERIAL)).isEqualTo(dto());
    }

    @Test
    void testUpdatePassesTheMaterialIdFirstAndTheUserIdSecond() {
        UpdateMaterialRequest request = new UpdateMaterialRequest(0L, "Java2", "new text");
        when(materialService.update(MATERIAL, USER, request)).thenReturn(dto());

        assertThat(controller.update(USER, MATERIAL, request)).isEqualTo(dto());
    }

    @Test
    void testDeletePassesTheMaterialIdFirstAndTheUserIdSecond() {
        controller.delete(USER, MATERIAL);

        verify(materialService).delete(MATERIAL, USER);
    }
}
