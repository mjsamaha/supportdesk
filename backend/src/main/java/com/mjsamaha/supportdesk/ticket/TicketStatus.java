package com.mjsamaha.supportdesk.ticket;

/**
 * TicketStatus represents the different states a ticket can be in within the
 * support desk system.
 */
public enum TicketStatus {

	// Represents a ticket that has been created but not yet addressed.

	OPEN,
	// Represents a ticket that is currently being worked on by an operator.

	IN_PROGRESS,
	// Represents a ticket that has been resolved but not yet closed.

	RESOLVED,
	// Represents a ticket that has been closed and is no longer active.
	CLOSED;

	/**
	 * Determines if the current ticket status can transition to the specified next
	 * status.
	 * 
	 * @param next
	 * @return
	 */
	public boolean canMoveTo(TicketStatus next) {
		return next.ordinal() == this.ordinal() + 1;
	}

}
