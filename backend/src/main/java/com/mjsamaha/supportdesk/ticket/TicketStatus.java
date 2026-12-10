package com.mjsamaha.supportdesk.ticket;

/**
 * Lifecycle states of a support ticket.
 * <p>
 * A ticket moves forward one state at a time:
 * {@code OPEN -> IN_PROGRESS -> RESOLVED -> CLOSED}.
 * See {@link #canMoveTo(TicketStatus)}.
 * @author mjsamaha
 * @version 1.0
 */
public enum TicketStatus {

	/** Created and waiting for an operator. */
	OPEN,

	/** Assigned and being worked on by an operator. */
	IN_PROGRESS,

	/** A resolution has been provided; awaiting closure. */
	RESOLVED,

	/** Finished; no further changes or comments are allowed. */
	CLOSED;

	/**
	 * Tells whether a ticket in this status may move to the given status.
	 * <p>
	 * Only the immediately following status is allowed, so skipping states,
	 * moving backward, or staying in the same state all return {@code false}.
	 *
	 * @implNote Relies on declaration order. Reordering or inserting constants
	 *           changes which transitions are valid.
	 *
	 * @param next the status being requested, must not be {@code null}
	 * @return {@code true} if {@code next} directly follows this status
	 */
	public boolean canMoveTo(TicketStatus next) {
		return next.ordinal() == this.ordinal() + 1;
	}

}