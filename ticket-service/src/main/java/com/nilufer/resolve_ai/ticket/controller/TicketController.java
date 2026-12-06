package com.nilufer.resolve_ai.ticket.controller;

import com.nilufer.resolve_ai.ticket.dto.CreateTicketRequest;
import com.nilufer.resolve_ai.ticket.dto.TicketResponse;
import com.nilufer.resolve_ai.ticket.dto.UpdateTicketStatusRequest;
import com.nilufer.resolve_ai.ticket.exception.NotFoundException;
import com.nilufer.resolve_ai.ticket.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketResponse addTicket(@Valid @RequestBody CreateTicketRequest createTicketRequest) {
        return ticketService.addTicket(createTicketRequest);
    }

    @GetMapping
    public List<TicketResponse> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @GetMapping("/{id}")
    public TicketResponse getTicketDetail(@PathVariable Long id) throws NotFoundException {
        return ticketService.getTicketById(id);
    }

    @PatchMapping("/{id}/status")
    public TicketResponse updateTicketStatus(@PathVariable Long id,
                                             @Valid @RequestBody UpdateTicketStatusRequest request)
            throws NotFoundException {
        return ticketService.updateTicketStatus(request, id);
    }
}
