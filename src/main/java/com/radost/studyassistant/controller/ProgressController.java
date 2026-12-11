package com.radost.studyassistant.controller;

import com.radost.studyassistant.model.dto.ProgressDTO;
import com.radost.studyassistant.service.ProgressService;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/users/{userId}")
@Validated
public class ProgressController {

    private final ProgressService progressService;

    public ProgressController(ProgressService progressService) {
        this.progressService = progressService;
    }

    @GetMapping("/progress")
    public List<ProgressDTO> getAll(@PathVariable @Positive Long userId) {
        return progressService.getAll(userId);
    }

    @GetMapping("/materials/{materialId}/progress")
    public ProgressDTO get(@PathVariable @Positive Long userId,
                           @PathVariable @Positive Long materialId) {
        return progressService.get(userId, materialId);
    }
}
