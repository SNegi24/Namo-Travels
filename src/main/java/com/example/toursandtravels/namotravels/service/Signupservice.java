package com.example.toursandtravels.namotravels.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder; // Important: use the general interface
import org.springframework.stereotype.Service;

import com.example.toursandtravels.namotravels.Entity.UserEntity;
import com.example.toursandtravels.namotravels.Repo.SignupRepository;

@Service
public class Signupservice {
	@Autowired
	private SignupRepository signupRepository;

	// Use the shared PasswordEncoder bean from SecurityConfig
	@Autowired
	private PasswordEncoder passwordEncoder;

	// Signup(Registery)
	public UserEntity registerUser(UserEntity signup) throws Exception {
		System.out.println("Registering user in DB");
		if (signupRepository.existsByUsername(signup.getUsername())) {
			throw new Exception("Username already exist, Try Something new.");
		}
		// Encode the password using the shared encoder
		signup.setPassword(passwordEncoder.encode(signup.getPassword()));
		return signupRepository.save(signup);
	}

	// Login(Authenticate) - This method can be kept for other uses but is NOT used by Spring Security for login.
	public boolean authenticate(String email, String rawpassword) {
		return signupRepository.findByEmail(email)
				.map(signup -> passwordEncoder.matches(rawpassword, signup.getPassword()))
				.orElse(false);
	}
}