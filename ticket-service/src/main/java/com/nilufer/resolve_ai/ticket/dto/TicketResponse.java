package com.nilufer.resolve_ai.ticket.dto;

import com.nilufer.resolve_ai.ticket.entity.Category;
import com.nilufer.resolve_ai.ticket.entity.Priority;
import com.nilufer.resolve_ai.ticket.entity.Ticket;
import com.nilufer.resolve_ai.ticket.entity.TicketStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.SuperBuilder;

@Data
@AllArgsConstructor
@SuperBuilder
public class TicketResponse {
    private Long id;
    private String title;
    private String description;
    private Priority priority;
    private TicketStatus status;
    private Category category;

    public static TicketResponse of(Ticket ticket) {
        return new TicketResponse(ticket.getId(),
                ticket.getTitle(),
                ticket.getDescription(),
                ticket.getPriority(),
                ticket.getStatus(),
                ticket.getCategory()
        );
    }
}
