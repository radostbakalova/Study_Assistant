package com.radost.studyassistant.service;

import com.radost.studyassistant.exception.ConflictException;
import com.radost.studyassistant.exception.DuplicateResourceException;
import com.radost.studyassistant.exception.ResourceNotFoundException;
import com.radost.studyassistant.mapper.MaterialMapper;
import com.radost.studyassistant.model.request.CreateMaterialRequest;
import com.radost.studyassistant.model.dto.MaterialDTO;
import com.radost.studyassistant.model.entity.Material;
import com.radost.studyassistant.model.entity.Progress;
import com.radost.studyassistant.model.entity.User;
import com.radost.studyassistant.model.request.UpdateMaterialRequest;
import com.radost.studyassistant.repository.MaterialRepository;
import com.radost.studyassistant.repository.ProgressRepository;
import com.radost.studyassistant.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaterialService {

    private final MaterialRepository materialRepository;
    private final ProgressRepository progressRepository;
    private final UserRepository userRepository;
    private final MaterialMapper materialMapper;

    public MaterialService(MaterialRepository materialRepository, ProgressRepository progressRepository,
                           UserRepository userRepository, MaterialMapper materialMapper) {
        this.materialRepository = materialRepository;
        this.progressRepository = progressRepository;
        this.userRepository = userRepository;
        this.materialMapper = materialMapper;
    }

    @Transactional
    public MaterialDTO create(CreateMaterialRequest request, Long userId) {
        User owner = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with " + userId + " not found."));

        if (materialRepository.existsByOwnerIdAndTitle(userId, request.title())) {
            throw new DuplicateResourceException("A material with this title already exists.");
        }
        Material saved = materialRepository.save(new Material(owner, request.title(), request.content()));
        progressRepository.save(new Progress(saved));
        return materialMapper.toDTO(saved);
    }

    @Transactional(readOnly = true)
    public MaterialDTO getById(Long materialId, Long ownerId) {
        Material material = materialRepository.findByIdAndOwnerId(materialId, ownerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Material with " + materialId + " not found for user with " + ownerId));
        return materialMapper.toDTO(material);
    }

    @Transactional(readOnly = true)
    public List<MaterialDTO> getAll(Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("User with " + ownerId + " not found."));
        return materialRepository.findByOwnerId(ownerId).stream()
                .map(materialMapper::toDTO)
                .toList();
    }

    @Transactional
    public MaterialDTO update(Long materialId, Long ownerId, UpdateMaterialRequest request) {
        Material material = materialRepository.findByIdAndOwnerId(materialId, ownerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Material with " + materialId + " not found for user with " + ownerId));
        if (!material.getVersion().equals(request.version())) {
            throw new ConflictException("The material was changed since you loaded it. Reload and try again.");
        }
        if (!material.getTitle().equals(request.title())
                && materialRepository.existsByOwnerIdAndTitle(ownerId, request.title())) {
            throw new DuplicateResourceException("A material with this title already exists.");
        }
        material.setTitle(request.title());
        material.setContent(request.content());
        return materialMapper.toDTO(materialRepository.saveAndFlush(material));
    }

    @Transactional
    public void delete(Long materialId, Long ownerId) {
        Material material = materialRepository.findByIdAndOwnerId(materialId, ownerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Material with " + materialId + " not found for user with " + ownerId));
        progressRepository.deleteByMaterialId(materialId);
        materialRepository.delete(material);
    }

}
