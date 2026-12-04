package com.radost.studyassistant.repository;

import com.radost.studyassistant.model.entity.Progress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProgressRepository extends JpaRepository<Progress, Long> {

    Optional<Progress> findByMaterialId(Long materialId);
    List<Progress> findByMaterialOwnerId(Long ownerId);
    void deleteByMaterialId(Long materialId);
}
