package com.example.toursandtravels.namotravels.Entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "flights")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String airline;

    @Column(name = "from_location")
    private String fromLocation;

    @Column(name = "to_location")
    private String toLocation;

    @Column(name = "departure_time")
    private String departureTime;

    private BigDecimal price;

  
    public Long getId() { 
    	return id; 
    	}
    public void setId(Long id) { 
    	this.id = id; 
    	}
    public String getAirline() { 
    	return airline; 
    	}
    public void setAirline(String airline) { 
    	this.airline = airline; 
    	}
    public String getFromLocation() { 
    	return fromLocation; 
    	}
    public void setFromLocation(String fromLocation) { 
    	this.fromLocation = fromLocation; 
    	}
    public String getToLocation() { 
    	return toLocation; 
    }
    public void setToLocation(String toLocation) { 
    	this.toLocation = toLocation; 
    	}
    public String getDepartureTime() { 
    	return departureTime; 
    }
    public void setDepartureTime(String departureTime) { 
    	this.departureTime = departureTime; 
    	}
    public BigDecimal getPrice() { 
    	return price;
    	}
    public void setPrice(BigDecimal price) {
    	this.price = price; 
    	}
}