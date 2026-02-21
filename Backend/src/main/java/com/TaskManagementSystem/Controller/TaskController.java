package com.TaskManagementSystem.Controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.TaskManagementSystem.DTO.TaskCreateRequest;
import com.TaskManagementSystem.DTO.TaskResponse;
import com.TaskManagementSystem.DTO.TaskUpdateRequest;
import com.TaskManagementSystem.Entity.Task;
import com.TaskManagementSystem.Entity.User;
import com.TaskManagementSystem.Enum.Role;
import com.TaskManagementSystem.Exception.ResourceNotFoundException;
import com.TaskManagementSystem.Repository.TaskRepository;
import com.TaskManagementSystem.Repository.UserRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

	private final TaskRepository taskRepository;
	private final UserRepository userRepository;

	public TaskController(TaskRepository taskRepository, UserRepository userRepository) {
		this.taskRepository = taskRepository;
		this.userRepository = userRepository;
	}

	private User currentUser(Principal principal) {
		return userRepository.findByEmail(principal.getName()).orElseThrow();
	}

	private TaskResponse toResponse(Task t) {
		return new TaskResponse(t.getId(), t.getTitle(), t.getDescription(), t.isCompleted(), t.getOwner().getId());
	}

	// USER: own tasks, ADMIN: all tasks
	@GetMapping
	public ResponseEntity<List<TaskResponse>> list(Principal principal) {
		User me = currentUser(principal);
		if (me.getRole() == Role.ADMIN) {
			return ResponseEntity.ok(taskRepository.findAll().stream().map(this::toResponse).toList());
		}
		return ResponseEntity.ok(taskRepository.findByOwnerId(me.getId()).stream().map(this::toResponse).toList());
	}

	@PostMapping
	public ResponseEntity<TaskResponse> create(Principal principal, @Valid @RequestBody TaskCreateRequest req) {
		User me = currentUser(principal);
		Task t = new Task();
		t.setTitle(req.getTitle());
		t.setDescription(req.getDescription());
		t.setCompleted(false);
		t.setOwner(me);
		return ResponseEntity.ok(toResponse(taskRepository.save(t)));
	}

	@PutMapping("/{id}")
	public ResponseEntity<TaskResponse> update(Principal principal, @PathVariable Long id,
			@RequestBody TaskUpdateRequest req) {
		User me = currentUser(principal);

		Task t;
		if (me.getRole() == Role.ADMIN) {
			t = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
		} else {
			t = taskRepository.findByIdAndOwnerId(id, me.getId())
					.orElseThrow(() -> new ResourceNotFoundException("Task not found"));
		}

		if (req.getTitle() != null)
			t.setTitle(req.getTitle());
		if (req.getDescription() != null)
			t.setDescription(req.getDescription());
		if (req.getCompleted() != null)
			t.setCompleted(req.getCompleted());

		return ResponseEntity.ok(toResponse(taskRepository.save(t)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(Principal principal, @PathVariable Long id) {
		User me = currentUser(principal);

		Task t;
		if (me.getRole() == Role.ADMIN) {
			t = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
		} else {
			t = taskRepository.findByIdAndOwnerId(id, me.getId())
					.orElseThrow(() -> new ResourceNotFoundException("Task not found"));
		}

		taskRepository.delete(t);
		return ResponseEntity.noContent().build();
	}

}
