package com.hardwarerental.user_service.dto;

import com.hardwarerental.user_service.model.UserRole;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserResponse {
    private Long id;
    private String email;
    private String fullName;
    private String phoneNumber;
    private UserRole role;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String profileImageUrl;
    private Boolean isActive;
    private LocalDateTime createdAt;
}
