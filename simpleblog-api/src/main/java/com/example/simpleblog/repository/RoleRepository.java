package com.example.simpleblog.repository;

import com.example.simpleblog.domain.Role;
import com.example.simpleblog.domain.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}
