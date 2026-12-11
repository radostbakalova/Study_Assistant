package com.radost.studyassistant.controller;

import com.radost.studyassistant.model.request.CreateMaterialRequest;
import com.radost.studyassistant.model.dto.MaterialDTO;
import com.radost.studyassistant.model.request.UpdateMaterialRequest;
import com.radost.studyassistant.service.MaterialService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/materials")
@Validated
public class MaterialController {

    private final MaterialService materialService;

    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @PostMapping
    public ResponseEntity<MaterialDTO> create(@PathVariable Long userId,
                                              @Valid @RequestBody CreateMaterialRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(materialService.create(request, userId));
    }

    @GetMapping
    public List<MaterialDTO> getAll(@PathVariable Long userId) {
        return materialService.getAll(userId);
    }

    @GetMapping("/{materialId}")
    public MaterialDTO getById(@PathVariable @Positive Long userId, @PathVariable @Positive Long materialId) {
        return materialService.getById(materialId, userId);
    }

    @PutMapping("/{materialId}")
    public MaterialDTO update(@PathVariable @Positive Long userId, @PathVariable @Positive Long materialId,
                              @Valid @RequestBody UpdateMaterialRequest request) {
        return materialService.update(materialId, userId, request);
    }

    @DeleteMapping("/{materialId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable @Positive Long userId, @PathVariable @Positive Long materialId) {
        materialService.delete(materialId, userId);
    }
}