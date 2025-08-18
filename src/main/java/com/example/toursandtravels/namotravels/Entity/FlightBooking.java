package com.example.toursandtravels.namotravels.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "flight_bookings")
public class FlightBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "user_id", nullable = false)
    private Long userId;
    @Column(name = "flight_id")
    private Long flightId;
    public Long getFlightId() {
		return flightId;
	}
	public void setFlightId(Long flightId) {
		this.flightId = flightId;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	private String name;
    private String email;
    private LocalDate travelDate;
    private String seatType;

    
    public Long getId() { 
    	return id; 
    	}
    public void setId(Long id) { 
    	this.id = id; 
    	}
    public String getName() { 
    	return name;
    }
    public void setName(String name) { 
    	this.name = name; 
    	}
    public String getEmail() {
    	return email;
    }
    public void setEmail(String email) { 
    	this.email = email; 
    	}
    public LocalDate getTravelDate() { 
    	return travelDate; 
    	}
    public void setTravelDate(LocalDate travelDate) { 
    	this.travelDate = travelDate;
    	}
    public String getSeatType() {
    	return seatType;
    	}
    public void setSeatType(String seatType) { 
    	this.seatType = seatType; 
    	}
}