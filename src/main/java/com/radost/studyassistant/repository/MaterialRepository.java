package com.radost.studyassistant.repository;

import com.radost.studyassistant.model.entity.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {

    List<Material> findByOwnerId(Long ownerId);
    Optional<Material> findByIdAndOwnerId(Long id, Long ownerId);
    boolean existsByOwnerIdAndTitle(Long ownerId, String title);
}
