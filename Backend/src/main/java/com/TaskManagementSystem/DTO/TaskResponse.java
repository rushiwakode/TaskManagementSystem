package com.TaskManagementSystem.DTO;

public class TaskResponse {

	private Long id;
	private String title;
	private String description;
	private boolean completed;
	private Long ownerId;

	public TaskResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TaskResponse(Long id, String title, String description, boolean completed, Long ownerId) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.completed = completed;
		this.ownerId = ownerId;
	}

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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean isCompleted() {
		return completed;
	}

	public void setCompleted(boolean completed) {
		this.completed = completed;
	}

	public Long getOwnerId() {
		return ownerId;
	}

	public void setOwnerId(Long ownerId) {
		this.ownerId = ownerId;
	}

}
