
package com.pixelarchive.webservice.service.impl;

import com.pixelarchive.webservice.dto.UserResponse;
import com.pixelarchive.webservice.entity.UserEntity;
import com.pixelarchive.webservice.repository.UserRepository;
import com.pixelarchive.webservice.service.AdminService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepo;

    public AdminServiceImpl(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> findAllUsers() {
        return userRepo.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void lockUser(String username) {
        UserEntity u = userRepo.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        u.setLocked(true);
        userRepo.save(u);
    }

    @Override
    public void unlockUser(String username) {
        UserEntity u = userRepo.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        u.setLocked(false);
        userRepo.save(u);
    }

    @Override
    public void deleteUser(String username) {
        UserEntity u = userRepo.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        userRepo.delete(u);
    }

    private UserResponse toDto(UserEntity u) {
        UserResponse dto = new UserResponse();
        dto.setId(u.getId());
        dto.setUsername(u.getUsername());
        dto.setDisplayName(u.getDisplayName());
        dto.setLocked(u.isLocked());
        return dto;
    }
}
