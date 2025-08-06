package com.example.toursandtravels.namotravels.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.toursandtravels.namotravels.Entity.UserEntity;

public interface SignupRepository extends JpaRepository<UserEntity, Long>{
	
	Optional<UserEntity> findByUsername(String username);
	boolean existsByUsername(String username);
	
	Optional<UserEntity> findByEmail(String email);
    boolean existsByEmail(String email);

}
