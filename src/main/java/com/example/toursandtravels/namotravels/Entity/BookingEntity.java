package com.example.toursandtravels.namotravels.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="bookings")
public class BookingEntity {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "user_id", nullable = false)
	    private Long userId;

	    @Column(name = "package_id", nullable = false)
	    private Long packageId;

	    @Column(name = "travel_date", nullable = false)
	    private LocalDate travelDate;

	    @Column(name = "num_travelers", nullable = false)
	    private int numTravelers;

	    @CreationTimestamp
	    @Column(name = "booking_date", nullable = false, updatable = false)
	    private LocalDateTime bookingDate;

	    @Column(nullable = false)
	    private String status = "CONFIRMED";

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Long getUserId() {
			return userId;
		}

		public void setUserId(Long userId) {
			this.userId = userId;
		}

		public Long getPackageId() {
			return packageId;
		}

		public void setPackageId(Long packageId) {
			this.packageId = packageId;
		}

		public LocalDate getTravelDate() {
			return travelDate;
		}

		public void setTravelDate(LocalDate travelDate) {
			this.travelDate = travelDate;
		}

		public int getNumTravelers() {
			return numTravelers;
		}

		public void setNumTravelers(int numTravelers) {
			this.numTravelers = numTravelers;
		}

		public LocalDateTime getBookingDate() {
			return bookingDate;
		}

		public void setBookingDate(LocalDateTime bookingDate) {
			this.bookingDate = bookingDate;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}
}