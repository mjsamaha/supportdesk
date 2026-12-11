package com.mjsamaha.supportdesk.ticket;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import com.mjsamaha.supportdesk.user.User;
import com.mjsamaha.supportdesk.user.UserRepository;
import com.mjsamaha.supportdesk.user.UserRole;

import jakarta.persistence.EntityManager;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers
class TicketPersistenceTest {

	@Container
	static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:16-alpine");

	@DynamicPropertySource
	static void datasource(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
		registry.add("spring.datasource.username", POSTGRES::getUsername);
		registry.add("spring.datasource.password", POSTGRES::getPassword);
	}

	@Autowired UserRepository users;
	@Autowired TicketRepository tickets;
	@Autowired CommentRepository comments;
	@Autowired EntityManager em;

	private User requester;
	private User operator;

	@BeforeEach
	void setUp() {
		requester = users.save(new User("google", "sub-1", "req@example.com", "Requester"));
		operator = new User("microsoft", "sub-2", "op@example.com", "Operator");
		operator.setRole(UserRole.OPERATOR);
		operator = users.save(operator);
	}

	@Test
	void saveAndFindTicket_roundTripsDefaultsAndTimestamps() {
		Ticket saved = tickets.saveAndFlush(new Ticket("VPN down", "Cannot connect", requester));
		em.clear(); // force a real SELECT

		Ticket found = tickets.findById(saved.getId()).orElseThrow();

		assertThat(found.getStatus()).isEqualTo(TicketStatus.OPEN);
		assertThat(found.getAssignee()).isNull();
		assertThat(found.getCreatedAt()).isNotNull();
		assertThat(found.getUpdatedAt()).isNotNull();
	}

	@Test
	void ticketQueries_filterByRequesterStatusAndAssignee() {
		Ticket open = tickets.save(new Ticket("A", "a", requester));
		Ticket mine = new Ticket("B", "b", requester);
		mine.setAssignee(operator);
		mine.setStatus(TicketStatus.IN_PROGRESS);
		tickets.save(mine);
		tickets.flush();
		em.clear();

		assertThat(tickets.findByRequesterIdOrderByCreatedAtDesc(requester.getId())).hasSize(2);
		assertThat(tickets.findByRequesterIdOrderByCreatedAtDesc(operator.getId())).isEmpty();
		assertThat(tickets.findByStatusOrderByCreatedAtAsc(TicketStatus.OPEN))
				.extracting(Ticket::getId).containsExactly(open.getId());
		assertThat(tickets.findByAssigneeIdOrderByCreatedAtDesc(operator.getId()))
				.extracting(Ticket::getId).containsExactly(mine.getId());
	}

	@Test
	void commentsByTicket_returnedInCreationOrder() {
		Ticket ticket = new Ticket("C", "c", requester);
		ticket.addComment(new Comment(requester, "first"));
		ticket.addComment(new Comment(operator, "second"));
		ticket.addComment(new Comment(requester, "third"));
		tickets.saveAndFlush(ticket);
		em.clear();

		List<Comment> result = comments.findByTicketIdOrderByCreatedAtAscIdAsc(ticket.getId());

		assertThat(result).extracting(Comment::getBody).containsExactly("first", "second", "third");
	}

	@Test
	void saveTicketWithUnknownRequester_violatesForeignKey() {
		User ghost = users.getReferenceById(999_999L); // proxy for a row that doesn't exist

		assertThrows(DataIntegrityViolationException.class,
				() -> tickets.saveAndFlush(new Ticket("X", "x", ghost)));
	}

	@Test
	void deleteUserWithTickets_violatesForeignKey() {
		tickets.saveAndFlush(new Ticket("D", "d", requester));

		users.delete(requester);

		assertThrows(DataIntegrityViolationException.class, () -> users.flush());
	}
}