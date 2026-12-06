package com.nilufer.resolve_ai.ticket.dto;

import com.nilufer.resolve_ai.ticket.entity.TicketStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateTicketStatusRequest {
    @NotNull(message = "Please declare a status")
    private TicketStatus status;
}
