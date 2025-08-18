package com.example.toursandtravels.namotravels.Repo;

import com.example.toursandtravels.namotravels.Entity.TrainBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; // Import List

public interface TrainBookingRepository extends JpaRepository<TrainBooking, Long> {

    List<TrainBooking> findByUserId(Long userId);
}