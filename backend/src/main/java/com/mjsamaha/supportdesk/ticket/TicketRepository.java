package com.mjsamaha.supportdesk.ticket;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

	List<Ticket> findByRequesterIdOrderByCreatedAtDesc(Long requesterId);

	List<Ticket> findByStatusOrderByCreatedAtAsc(TicketStatus status);

	List<Ticket> findByAssigneeIdOrderByCreatedAtDesc(Long assigneeId);

}
