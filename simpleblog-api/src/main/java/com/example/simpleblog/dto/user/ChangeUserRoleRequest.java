package com.example.simpleblog.dto.user;

import com.example.simpleblog.domain.RoleName;
import jakarta.validation.constraints.NotNull;

public class ChangeUserRoleRequest {

    @NotNull(message = "Role không được để trống")
    private RoleName role;

    public RoleName getRole() {
        return role;
    }

    public void setRole(RoleName role) {
        this.role = role;
    }
}
