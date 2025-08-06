package com.example.toursandtravels.namotravels.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.toursandtravels.namotravels.Entity.BookingEntity;
import com.example.toursandtravels.namotravels.Repo.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public BookingEntity saveBooking(BookingEntity booking) {
        return bookingRepository.save(booking);
    }

    public List<BookingEntity> getAllBookings() {
        return bookingRepository.findAll();
    }

    public BookingEntity getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }


    public List<BookingEntity> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }
}