package com.serviceHive.dto;

import java.time.LocalDateTime;

public class SwapRequestViewDTO {
    private Long id;
    private String requesterName;
    private String receiverName;
    private String mySlotTitle;
    private String theirSlotTitle;
    private String status;
    private LocalDateTime createdAt;

    // Constructors
    public SwapRequestViewDTO() {}

    public SwapRequestViewDTO(Long id, String requesterName, String receiverName,
                              String mySlotTitle, String theirSlotTitle,
                              String status, LocalDateTime createdAt) {
        this.id = id;
        this.requesterName = requesterName;
        this.receiverName = receiverName;
        this.mySlotTitle = mySlotTitle;
        this.theirSlotTitle = theirSlotTitle;
        this.status = status;
        this.createdAt = createdAt;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRequesterName() {
		return requesterName;
	}

	public void setRequesterName(String requesterName) {
		this.requesterName = requesterName;
	}

	public String getReceiverName() {
		return receiverName;
	}

	public void setReceiverName(String receiverName) {
		this.receiverName = receiverName;
	}

	public String getMySlotTitle() {
		return mySlotTitle;
	}

	public void setMySlotTitle(String mySlotTitle) {
		this.mySlotTitle = mySlotTitle;
	}

	public String getTheirSlotTitle() {
		return theirSlotTitle;
	}

	public void setTheirSlotTitle(String theirSlotTitle) {
		this.theirSlotTitle = theirSlotTitle;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}
