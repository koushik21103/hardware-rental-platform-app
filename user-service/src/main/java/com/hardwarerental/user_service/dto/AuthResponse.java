package com.hardwarerental.user_service.dto;

import com.hardwarerental.user_service.model.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String email;
    private String fullName;
    private UserRole role;
    private Long userId;
}
