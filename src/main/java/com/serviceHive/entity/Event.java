package com.serviceHive.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.serviceHive.Enum.EventStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "events")
public class Event {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    @Enumerated(EnumType.STRING)
    private EventStatus status; // BUSY, SWAPPABLE, SWAP_PENDING

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private User owner;

    @OneToMany(mappedBy = "mySlot")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<SwapRequest> mySwapRequests;

    @OneToMany(mappedBy = "theirSlot")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<SwapRequest> theirSwapRequests;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public LocalDateTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}

	public EventStatus getStatus() {
		return status;
	}

	public void setStatus(EventStatus status) {
		this.status = status;
	}

	public User getOwner() {
		return owner;
	}

	public void setOwner(User owner) {
		this.owner = owner;
	}

	public List<SwapRequest> getMySwapRequests() {
		return mySwapRequests;
	}

	public void setMySwapRequests(List<SwapRequest> mySwapRequests) {
		this.mySwapRequests = mySwapRequests;
	}

	public List<SwapRequest> getTheirSwapRequests() {
		return theirSwapRequests;
	}

	public void setTheirSwapRequests(List<SwapRequest> theirSwapRequests) {
		this.theirSwapRequests = theirSwapRequests;
	}
    
    
}
