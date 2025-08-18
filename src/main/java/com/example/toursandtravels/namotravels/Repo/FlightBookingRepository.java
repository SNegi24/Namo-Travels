package com.example.toursandtravels.namotravels.Repo;

import com.example.toursandtravels.namotravels.Entity.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; // Import List

public interface FlightBookingRepository extends JpaRepository<FlightBooking, Long> {

    List<FlightBooking> findByUserId(Long userId);
}