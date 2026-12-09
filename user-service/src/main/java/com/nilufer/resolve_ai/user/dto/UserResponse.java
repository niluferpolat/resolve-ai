package com.nilufer.resolve_ai.user.dto;

import com.nilufer.resolve_ai.user.entity.Role;
import com.nilufer.resolve_ai.user.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
@AllArgsConstructor
public class UserResponse {
    private String name;
    private String email;
    private Role role;
    private LocalDateTime createdDate;

    public static UserResponse of(User user) {
        return new UserResponse(user.getName(), user.getEmail(), user.getRole(), user.getCreatedAt());
    }
}
