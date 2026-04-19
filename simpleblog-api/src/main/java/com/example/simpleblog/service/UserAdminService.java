package com.example.simpleblog.service;

import com.example.simpleblog.domain.AppUser;
import com.example.simpleblog.domain.Role;
import com.example.simpleblog.dto.user.ChangeUserRoleRequest;
import com.example.simpleblog.dto.user.UserSummaryResponse;
import com.example.simpleblog.exception.ResourceNotFoundException;
import com.example.simpleblog.repository.RoleRepository;
import com.example.simpleblog.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserAdminService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserAdminService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public List<UserSummaryResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> new UserSummaryResponse(
                        user.getId(),
                        user.getUsername(),
                        user.getEmail(),
                        user.getFullName(),
                        user.getRole().getName().name()
                ))
                .toList();
    }

    public UserSummaryResponse changeRole(Long userId, ChangeUserRoleRequest request) {
        AppUser user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Role role = roleRepository.findByName(request.getRole())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));
        user.setRole(role);
        AppUser saved = userRepository.save(user);
        return new UserSummaryResponse(saved.getId(), saved.getUsername(), saved.getEmail(), saved.getFullName(), saved.getRole().getName().name());
    }
}
