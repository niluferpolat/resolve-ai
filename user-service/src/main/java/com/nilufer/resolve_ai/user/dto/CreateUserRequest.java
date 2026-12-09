package com.nilufer.resolve_ai.user.dto;

import com.nilufer.resolve_ai.user.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateUserRequest {
    @NotNull(message = "Name should not be null")
    @Size(min = 3,message = "Name should be at least 3 letters")
    private String name;

    @Email(message = "Please write a valid email")
    @NotNull(message = "Email should not be null")
    private String email;

    @NotNull(message = "Role should not be null")
    private Role role;
}
