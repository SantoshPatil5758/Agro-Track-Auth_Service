package com.agrotrack.authservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agrotrack.authservice.dto.LoginRequest;
import com.agrotrack.authservice.dto.RegisterRequest;
import com.agrotrack.authservice.service.AuthService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/Auth")
public class AuthController {

	@Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	private ResponseEntity<RegisterRequest> registerUser(@RequestBody RegisterRequest registerRequest){
		authService.registerUser(registerRequest);
		return ResponseEntity.ok(registerRequest);
		
	}
	
	@PostMapping("/login")
	private String login(@RequestBody LoginRequest loginRequest) {
		return authService.login(loginRequest);
	}
}
