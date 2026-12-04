package com.radost.studyassistant.service;

import com.radost.studyassistant.exception.ResourceNotFoundException;
import com.radost.studyassistant.mapper.ProgressMapper;
import com.radost.studyassistant.model.dto.ProgressDTO;
import com.radost.studyassistant.model.entity.Material;
import com.radost.studyassistant.model.entity.Progress;
import com.radost.studyassistant.model.entity.User;
import com.radost.studyassistant.repository.MaterialRepository;
import com.radost.studyassistant.repository.ProgressRepository;
import com.radost.studyassistant.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProgressService {

    private final ProgressRepository progressRepository;
    private final MaterialRepository materialRepository;
    private final UserRepository userRepository;
    private final ProgressMapper progressMapper;

    public ProgressService(ProgressRepository progressRepository,
                           MaterialRepository materialRepository,
                           UserRepository userRepository,
                           ProgressMapper progressMapper) {
        this.progressRepository = progressRepository;
        this.materialRepository = materialRepository;
        this.userRepository = userRepository;
        this.progressMapper = progressMapper;
    }

    @Transactional(readOnly = true)
    public List<ProgressDTO> getAll(Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("User with " + ownerId + " not found."));
        return progressRepository.findByMaterialOwnerId(ownerId).stream()
                .map(progressMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProgressDTO get(Long ownerId, Long materialId) {
        Material material = materialRepository.findByIdAndOwnerId(materialId, ownerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Material with " + materialId + " not found for user with " + ownerId));
        Progress progress = progressRepository.findByMaterialId(materialId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Progress with material id " + materialId + " not found."));
        return progressMapper.toDTO(progress);
    }
}
