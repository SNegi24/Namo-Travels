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

	
	@Autowired
	private PasswordEncoder passwordEncoder;

	
	public UserEntity registerUser(UserEntity signup) throws Exception {
		System.out.println("Registering user in DB");
		if (signupRepository.existsByUsername(signup.getUsername())) {
			throw new Exception("Username already exist, Try Something new.");
		}
		
		signup.setPassword(passwordEncoder.encode(signup.getPassword()));
		return signupRepository.save(signup);
	}

	
	public boolean authenticate(String email, String rawpassword) {
		return signupRepository.findByEmail(email)
				.map(signup -> passwordEncoder.matches(rawpassword, signup.getPassword()))
				.orElse(false);
	}
}