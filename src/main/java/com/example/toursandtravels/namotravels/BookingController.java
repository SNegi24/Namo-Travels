package com.example.toursandtravels.namotravels;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.toursandtravels.namotravels.Entity.BookingEntity;
import com.example.toursandtravels.namotravels.service.BookingService;


@RestController
@RequestMapping("/api/bookings")
public class BookingController {
	@Autowired
    private BookingService bookingService;

    @PostMapping("/add")
    public BookingEntity addBooking(@RequestBody BookingEntity booking) {
        return bookingService.saveBooking(booking);
    }


}