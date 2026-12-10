package com.mjsamaha.supportdesk.user;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * A person who signed in through an external identity provider.
 * <p>
 * Identity is the pair {@code (provider, providerSubject)}; the same email
 * used with two providers produces two separate users.
 */
@Entity
@Table(name = "users", uniqueConstraints = @UniqueConstraint(name = "uq_users_provider_subject", columnNames = {
		"provider", "provider_subject" }))
class User {
	
	private Long id;
	
	private String provider;
	
	private String providerSubject;
	
	private String email;
	
	private String name;
	
	private UserRole role = UserRole.USER;
	
	private Instant createdAt;
	
	protected User() {
		
	}
	
	public User(String provider, String providerSubject, String email, String name) {
		this.provider = provider;
		this.providerSubject = providerSubject;
		this.email = email;
		this.name = name;
	}

	public Long getId() {
		return id;
	}

	public String getProvider() {
		return provider;
	}

	public String getProviderSubject() {
		return providerSubject;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public UserRole getRole() {
		return role;
	}

	public void setRole(UserRole role) {
		this.role = role;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}
	

}
