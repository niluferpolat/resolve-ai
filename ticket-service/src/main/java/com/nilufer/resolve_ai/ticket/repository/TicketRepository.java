package com.nilufer.resolve_ai.ticket.repository;

import com.nilufer.resolve_ai.ticket.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}
