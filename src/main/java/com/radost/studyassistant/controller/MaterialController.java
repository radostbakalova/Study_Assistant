package com.radost.studyassistant.controller;

import com.radost.studyassistant.model.dto.CreateMaterialRequest;
import com.radost.studyassistant.model.dto.MaterialDTO;
import com.radost.studyassistant.model.entity.Material;
import com.radost.studyassistant.model.entity.User;
import com.radost.studyassistant.repository.MaterialRepository;
import com.radost.studyassistant.repository.UserRepository;
import com.radost.studyassistant.service.MaterialService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/materials")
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
    public MaterialDTO getById(@PathVariable Long userId, @PathVariable Long materialId) {
        return materialService.getById(userId, materialId);
    }

    @DeleteMapping("/{materialId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long userId, @PathVariable Long materialId) {
        materialService.delete(userId, materialId);
    }
}