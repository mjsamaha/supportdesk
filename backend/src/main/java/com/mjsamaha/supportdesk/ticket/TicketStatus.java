package com.mjsamaha.supportdesk.ticket;

public enum TicketStatus {
	
	OPEN, IN_PROGRESS, RESOLVED, CLOSED;
	
	public boolean canMoveTo(TicketStatus next) {
		return next.ordinal() == this.ordinal() + 1;
	}

}
