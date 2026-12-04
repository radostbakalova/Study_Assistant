package com.radost.studyassistant.mapper;

import com.radost.studyassistant.model.dto.ProgressDTO;
import com.radost.studyassistant.model.entity.Material;
import com.radost.studyassistant.model.entity.Progress;
import org.springframework.stereotype.Component;

@Component
public class ProgressMapper {

    public ProgressDTO toDTO(Progress progress) {
        Material material = progress.getMaterial();
        return new ProgressDTO(material.getId(), material.getTitle(),
                progress.getLastScore(), progress.getBestScore(), progress.getAttempts());
    }
}
