package com.example.toursandtravels.namotravels;

import com.example.toursandtravels.namotravels.Entity.TrainBooking;
import com.example.toursandtravels.namotravels.Entity.UserEntity;
import com.example.toursandtravels.namotravels.Repo.TrainBookingRepository;
import com.example.toursandtravels.namotravels.Repo.SignupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/trains")
public class TrainController {

    @Autowired
    private TrainBookingRepository trainBookingRepository;

    @Autowired
    private SignupRepository signupRepository;

    @GetMapping("/booking")
    public String showTrainBookingForm(Model model) {
        model.addAttribute("booking", new TrainBooking());
        return "train-booking";
    }

    @PostMapping("/booking")
    public String submitTrainBooking(@ModelAttribute("booking") TrainBooking booking, Authentication authentication) {
        String userEmail = authentication.getName();
        UserEntity user = signupRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found for email: " + userEmail));
        booking.setUserId(user.getId());
        trainBookingRepository.save(booking);
        return "redirect:/my-account";
    }

    // --- ADD THIS NEW METHOD ---
    @PostMapping("/booking/delete/{id}")
    public String deleteTrainBooking(@PathVariable("id") Long bookingId, Authentication authentication) {
        String userEmail = authentication.getName();
        UserEntity user = signupRepository.findByEmail(userEmail).get();
        
        // Security check: Ensure the booking belongs to the logged-in user before deleting
        trainBookingRepository.findById(bookingId).ifPresent(booking -> {
            if (booking.getUserId().equals(user.getId())) {
                trainBookingRepository.deleteById(bookingId);
            }
        });
        
        return "redirect:/my-account";
    }
}