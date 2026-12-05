package com.nilufer.resolve_ai.ticket.dto;

import com.nilufer.resolve_ai.ticket.entity.Category;
import com.nilufer.resolve_ai.ticket.entity.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateTicketRequest {
    @NotNull(message = "User id is required")
    private Long userId;

    @NotBlank(message = "Title is required")
    @Size(min = 5, message = "Title must be at least 5 characters length")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(min = 5, message = "Description must be at least 5 characters length")
    private String description;

    @NotNull
    private Category category;

    @NotNull
    private Priority priority;
}
