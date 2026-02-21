package com.TaskManagementSystem.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TaskManagementSystem.DTO.AuthResponse;
import com.TaskManagementSystem.DTO.LoginRequest;
import com.TaskManagementSystem.DTO.RegisterRequest;
import com.TaskManagementSystem.Entity.User;
import com.TaskManagementSystem.Enum.Role;
import com.TaskManagementSystem.Repository.UserRepository;
import com.TaskManagementSystem.Security.JwtService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	private final UserRepository userRepository;
	private final PasswordEncoder encoder;
	private final AuthenticationManager authManager;
	private final JwtService jwtService;

	public AuthController(UserRepository userRepository, PasswordEncoder encoder, AuthenticationManager authManager,
			JwtService jwtService) {
		this.userRepository = userRepository;
		this.encoder = encoder;
		this.authManager = authManager;
		this.jwtService = jwtService;
	}

	@PostMapping("/register")
	public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest req) {
		if (userRepository.existsByEmail(req.getEmail())) {
			throw new IllegalArgumentException("Email already registered");
		}

		Role role = (req.getAdmin() != null && req.getAdmin()) ? Role.ADMIN : Role.USER;

		User u = new User(req.getName(), req.getEmail(), encoder.encode(req.getPassword()), role);
		userRepository.save(u);

		String token = jwtService.generateToken(u.getEmail(), u.getRole().name());
		return ResponseEntity.ok(new AuthResponse(token, u.getRole().name(), u.getEmail()));
	}

	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
		authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));

		User u = userRepository.findByEmail(req.getEmail()).orElseThrow();
		String token = jwtService.generateToken(u.getEmail(), u.getRole().name());
		return ResponseEntity.ok(new AuthResponse(token, u.getRole().name(), u.getEmail()));
	}

}
