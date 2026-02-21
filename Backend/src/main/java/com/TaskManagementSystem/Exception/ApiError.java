package com.TaskManagementSystem.Exception;

import java.time.Instant;

public class ApiError {

	private Instant timestamp = Instant.now();
	private int status;
	private String message;

	public ApiError() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ApiError(int status, String message) {
		super();
		this.status = status;
		this.message = message;
	}

	public Instant getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Instant timestamp) {
		this.timestamp = timestamp;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
