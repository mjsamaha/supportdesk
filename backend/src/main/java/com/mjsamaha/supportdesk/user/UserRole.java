package com.mjsamaha.supportdesk.user;

/**
 * Roles a user can hold in SupportDesk.
 * <p>
 * The role determines which portal a user sees and which API routes they can
 * call. New users default to {@link #USER}; {@link #OPERATOR} is granted
 * explicitly.
 * @author mjsamaha
 * @version 1.0
 */
public enum UserRole {

	/** A requester who submits tickets and views only their own. */
	USER,

	/**
	 * Support staff who view all tickets, assign tickets to themselves, update
	 * status, comment and provide resolutions.
	 */
	OPERATOR

}