package com.example.toursandtravels.namotravels.Repo;

import com.example.toursandtravels.namotravels.Entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightRepository extends JpaRepository<Flight, Long> {
}