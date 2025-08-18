package com.example.toursandtravels.namotravels.service;

import com.example.toursandtravels.namotravels.Entity.BookingEntity;
import com.example.toursandtravels.namotravels.Repo.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public BookingEntity saveBooking(BookingEntity booking) {
        return bookingRepository.save(booking);
    }

    public BookingEntity getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    public List<BookingEntity> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}