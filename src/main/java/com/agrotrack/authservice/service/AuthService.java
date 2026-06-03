package com.agrotrack.authservice.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.agrotrack.authservice.dto.LoginRequest;
import com.agrotrack.authservice.dto.RegisterRequest;
import com.agrotrack.authservice.entity.User;
import com.agrotrack.authservice.repository.AuthRepository;

@Service
public class AuthService {
	
	@Autowired
	private AuthRepository authRepository;
	
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	public String registerUser(RegisterRequest registerRequest) {
		if(authRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
			return "Email already exist";
		}
		
		User user = new User();
		
		user.setFirstname(registerRequest.getFirstname());
		user.setLastname(registerRequest.getLastname());
		user.setEmail(registerRequest.getEmail());
		user.setMobilenumber(registerRequest.getMobilenumber());
		user.setPassword(encoder.encode(registerRequest.getPassword()));
		user.setChoosevariant(registerRequest.getChoosevariant());
		authRepository.save(user);
		return "User Register Successfully";
		
	}

	public String login(LoginRequest loginRequest) {
	User user = authRepository.findByEmail(loginRequest.getEmail()).orElse(null);
	
	if(user == null) {
		return "User not Found";
	}
	
	boolean passwordMatch = encoder.matches(loginRequest.getPassword(), user.getPassword());
		
	if(!passwordMatch) {
		return "Invalid Password";
	}
	
	return "Login Successful";
	}

}
