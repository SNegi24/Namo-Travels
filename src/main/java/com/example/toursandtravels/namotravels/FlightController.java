package com.example.toursandtravels.namotravels;

import com.example.toursandtravels.namotravels.Entity.Flight;
import com.example.toursandtravels.namotravels.Entity.FlightBooking;
import com.example.toursandtravels.namotravels.Entity.UserEntity;
import com.example.toursandtravels.namotravels.Repo.FlightBookingRepository;
import com.example.toursandtravels.namotravels.Repo.FlightRepository;
import com.example.toursandtravels.namotravels.Repo.SignupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/flights") 
public class FlightController {

    @Autowired private FlightRepository flightRepository;
    @Autowired private FlightBookingRepository flightBookingRepository;
    @Autowired private SignupRepository signupRepository;

    
    @GetMapping
    public String showFlightsPage(Model model) {
        model.addAttribute("flights", flightRepository.findAll());
        return "flights"; 
    }

    
    @GetMapping("/booking")
    public String showFlightBookingForm(@RequestParam("flightId") Long flightId, Model model) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));
        
        model.addAttribute("flight", flight);
        model.addAttribute("booking", new FlightBooking());
        return "flight-booking";
    }

   
    @PostMapping("/booking")
    public String submitFlightBooking(@ModelAttribute("booking") FlightBooking booking, 
                                      @RequestParam("flightId") Long flightId, 
                                      Authentication authentication) {
        UserEntity user = signupRepository.findByEmail(authentication.getName()).get();
        
        booking.setUserId(user.getId());
        booking.setFlightId(flightId);
        flightBookingRepository.save(booking);
        
        return "redirect:/my-account";
    }

  
    @PostMapping("/booking/delete/{id}")
    public String deleteFlightBooking(@PathVariable("id") Long bookingId, Authentication authentication) {
        UserEntity user = signupRepository.findByEmail(authentication.getName()).get();
        flightBookingRepository.findById(bookingId).ifPresent(b -> {
            if (b.getUserId().equals(user.getId())) {
                flightBookingRepository.deleteById(bookingId);
            }
        });
        return "redirect:/my-account";
    }
}