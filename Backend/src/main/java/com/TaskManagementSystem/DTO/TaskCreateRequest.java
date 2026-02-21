package com.TaskManagementSystem.DTO;

import jakarta.validation.constraints.NotBlank;

public class TaskCreateRequest {

	@NotBlank
	private String title;

	private String description;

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

}
