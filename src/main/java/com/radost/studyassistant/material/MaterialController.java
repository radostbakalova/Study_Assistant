package com.radost.studyassistant.material;

import com.radost.studyassistant.model.entity.Material;
import com.radost.studyassistant.model.entity.User;
import com.radost.studyassistant.repository.MaterialRepository;
import com.radost.studyassistant.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("api/users/{userId}/materials")
public class MaterialController {

    private final MaterialRepository materials;
    private final UserRepository users;

    public MaterialController(MaterialRepository materials, UserRepository users) {
        this.materials = materials;
        this.users = users;
    }

    @PostMapping
    public Material create(@PathVariable Long userId, @RequestBody Material material) {
        User user = users.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        material.setUser(user);
        return materials.save(material);
    }

    @GetMapping
    public List<Material> list(@PathVariable Long userId) {
        return materials.findByUserId(userId);
    }

    @GetMapping("/{id}")
    public Material get(@PathVariable Long userId, @PathVariable Long id) {
        return materials.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
