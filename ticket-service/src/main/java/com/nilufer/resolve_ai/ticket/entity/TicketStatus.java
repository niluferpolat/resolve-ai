package com.nilufer.resolve_ai.ticket.entity;

import java.util.Set;

public enum TicketStatus {

    OPEN {
        @Override
        public Set<TicketStatus> allowedTransitions() {
            return Set.of(IN_PROGRESS);
        }
    }, IN_PROGRESS {
        @Override
        public Set<TicketStatus> allowedTransitions() {
            return Set.of(RESOLVED);
        }
    }, RESOLVED {
        @Override
        public Set<TicketStatus> allowedTransitions() {
            return Set.of(CLOSED);
        }
    }, CLOSED {
        @Override
        public Set<TicketStatus> allowedTransitions() {
            return Set.of();
        }
    };

    public abstract Set<TicketStatus> allowedTransitions();

    public boolean canTransitionTo(TicketStatus next) {
        return allowedTransitions().contains(next);
    }

    public TicketStatus transitionTo(TicketStatus next) {
        if (!canTransitionTo(next)) {
            throw new IllegalStateException(String.format("Invalid transition from %s to %s", this, next));
        }
        return next;
    }
}
