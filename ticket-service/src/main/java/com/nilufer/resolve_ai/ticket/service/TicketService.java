package com.nilufer.resolve_ai.ticket.service;

import com.nilufer.resolve_ai.ticket.dto.CreateTicketRequest;
import com.nilufer.resolve_ai.ticket.dto.TicketResponse;
import com.nilufer.resolve_ai.ticket.entity.Ticket;
import com.nilufer.resolve_ai.ticket.entity.TicketStatus;
import com.nilufer.resolve_ai.ticket.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepository;

    public List<TicketResponse> getAllTickets() {
        return ticketRepository.findAll().stream()
                .map(TicketResponse::of)
                .toList();
    }

    public TicketResponse addTicket(CreateTicketRequest ticketRequest) {
        Ticket newTicket = Ticket.builder()
                .title(ticketRequest.getTitle())
                .description(ticketRequest.getDescription())
                .priority(ticketRequest.getPriority())
                .category(ticketRequest.getCategory())
                .userId(ticketRequest.getUserId())
                .status(TicketStatus.OPEN)
                .build();

        Ticket savedTicket = ticketRepository.save(newTicket);
        return TicketResponse.of(savedTicket);
    }

    public TicketResponse getTicketById(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException());


        return TicketResponse.of(ticket);
    }

}
