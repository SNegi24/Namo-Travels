package com.example.toursandtravels.namotravels.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.toursandtravels.namotravels.Entity.BookingEntity;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
		List<BookingEntity> findByUserId(Long userId);

}