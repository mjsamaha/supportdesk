package com.mjsamaha.supportdesk.user;

/**
 * UserRole represents the different roles a user can have within the support
 * desk system.
 */
public enum UserRole {

	// Represents a user who can create and manage their own tickets, but does not
	// have administrative privileges.
	USER,

	// Represents a user who can manage tickets, assign them to other users, and has
	// some administrative privileges.
	OPERATOR

}
