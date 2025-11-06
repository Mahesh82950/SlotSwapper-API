package com.serviceHive.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnore
    private String passwordHash;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Event> events;

    @OneToMany(mappedBy = "requester", cascade = CascadeType.ALL)
    private List<SwapRequest> outgoingRequests;

    @OneToMany(mappedBy = "receiver", cascade = CascadeType.ALL)
    private List<SwapRequest> incomingRequests;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public List<Event> getEvents() {
		return events;
	}

	public void setEvents(List<Event> events) {
		this.events = events;
	}

	public List<SwapRequest> getOutgoingRequests() {
		return outgoingRequests;
	}

	public void setOutgoingRequests(List<SwapRequest> outgoingRequests) {
		this.outgoingRequests = outgoingRequests;
	}

	public List<SwapRequest> getIncomingRequests() {
		return incomingRequests;
	}

	public void setIncomingRequests(List<SwapRequest> incomingRequests) {
		this.incomingRequests = incomingRequests;
	}
    
}
