package com.example.toursandtravels.namotravels.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "train_bookings")
public class TrainBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "user_id", nullable = false)
    private Long userId;
    public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	private String name;
    private String email;
    private LocalDate travelDate;
    private String seatClass;

    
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
    public String getSeatClass() {
    	return seatClass; 
    	}
    public void setSeatClass(String seatClass) { 
    	this.seatClass = seatClass; 
    	}
}