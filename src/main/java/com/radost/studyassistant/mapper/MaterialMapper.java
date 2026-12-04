package com.radost.studyassistant.mapper;

import com.radost.studyassistant.model.dto.CreateMaterialRequest;
import com.radost.studyassistant.model.dto.MaterialDTO;
import com.radost.studyassistant.model.entity.Material;
import com.radost.studyassistant.model.entity.User;
import org.springframework.stereotype.Component;

@Component
public class MaterialMapper {

    public MaterialDTO toDTO(Material material) {
        return new MaterialDTO(material.getId(), material.getOwner().getId(),
                material.getTitle(), material.getContent());
    }

    public Material toEntity(CreateMaterialRequest request, User owner) {
        return new Material(owner, request.title(), request.content());
    }
}
