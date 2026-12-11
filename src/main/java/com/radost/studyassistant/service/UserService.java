package com.radost.studyassistant.service;

import com.radost.studyassistant.exception.ConflictException;
import com.radost.studyassistant.exception.ResourceNotFoundException;
import com.radost.studyassistant.mapper.UserMapper;
import com.radost.studyassistant.model.request.CreateUserRequest;
import com.radost.studyassistant.model.dto.UserDTO;
import com.radost.studyassistant.model.entity.Role;
import com.radost.studyassistant.model.entity.User;
import com.radost.studyassistant.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Transactional
    public UserDTO create(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new ConflictException("A user with this email already exists.");
        }
        if (userRepository.existsByUsername(request.username())) {
            throw new ConflictException("A user with this username already exists.");
        }
        User saved = userRepository.save(new User(request.username(), request.password(), request.email(), Role.USER));
        return userMapper.toDTO(saved);
    }

    @Transactional(readOnly = true)
    public UserDTO get(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("User with " + id + " not found."));
    }

    @Transactional(readOnly = true)
    public List<UserDTO> list() {
        return userRepository.findAll().stream().map(userMapper::toDTO).toList();
    }

    @Transactional
    public void delete(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with " + id + " not found."));
        userRepository.deleteById(id);
    }
}
