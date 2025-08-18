package com.example.toursandtravels.namotravels;

import com.example.toursandtravels.namotravels.Entity.*;
import com.example.toursandtravels.namotravels.Repo.*;
import com.example.toursandtravels.namotravels.service.BookingService;
import com.example.toursandtravels.namotravels.service.Signupservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


class BookingViewModel {
    private BookingEntity bookingDetails;
    private PackageEntity packageDetails;
    public BookingViewModel(BookingEntity b, PackageEntity p) { this.bookingDetails = b; this.packageDetails = p; }
    public BookingEntity getBookingDetails() { return bookingDetails; }
    public PackageEntity getPackageDetails() { return packageDetails; }
}

class FlightBookingViewModel {
    private FlightBooking bookingDetails;
    private Flight flightDetails;
    public FlightBookingViewModel(FlightBooking b, Flight f) { this.bookingDetails = b; this.flightDetails = f; }
    public FlightBooking getBookingDetails() { return bookingDetails; }
    public Flight getFlightDetails() { return flightDetails; }
}

@Controller
public class HomeController {

    @Autowired private Signupservice signupservice;
    @Autowired private BookingService bookingService;
    @Autowired private FlightBookingRepository flightBookingRepository;
    @Autowired private TrainBookingRepository trainBookingRepository;
    @Autowired private SignupRepository signupRepository;
    @Autowired private PackageRepository packageRepository;
    @Autowired private FlightRepository flightRepository;

  
    @GetMapping({"/", "/index"})
    public String showIndexPage(Model model) {
        model.addAttribute("flights", flightRepository.findAll());
        return "index";
    }

    
    @GetMapping("/packages")
    public String showPackagesPage(Model model) {
        model.addAttribute("packages", packageRepository.findAll());
        return "packages";
    }

    @GetMapping("/hotels")
    public String showHotelsPage() { return "hotels"; }

    @GetMapping("/trains")
    public String showTrainsPage() { return "trains"; }
    
   
    @GetMapping("/login")
    public String showLoginForm() { return "login"; }

    @GetMapping("/signup")
    public String showSignupForm() { return "signup"; }

    @PostMapping("/usersignup")
    public String signup(@RequestParam("username") String username, @RequestParam("email") String email, @RequestParam("password") String password) {
        try {
            UserEntity user = new UserEntity(username, email, password);
            signupservice.registerUser(user);
            return "redirect:/login";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/signup?error";
        }
    }

   
    @GetMapping("/booking")
    public String showBookingPage(@RequestParam("packageId") Long packageId, Model model) {
        packageRepository.findById(packageId).ifPresent(pkg -> model.addAttribute("package", pkg));
        return "booking";
    }
    
    @PostMapping("/create-booking")
    public String createBooking(@RequestParam("packageId") Long packageId, @RequestParam("travelDate") String travelDate, @RequestParam("numTravelers") int numTravelers, Authentication authentication) {
        UserEntity user = signupRepository.findByEmail(authentication.getName()).get();
        BookingEntity booking = new BookingEntity();
        booking.setUserId(user.getId());
        booking.setPackageId(packageId);
        booking.setTravelDate(LocalDate.parse(travelDate));
        booking.setNumTravelers(numTravelers);
        bookingService.saveBooking(booking);
        return "redirect:/my-account";
    }

 
    @GetMapping("/my-account")
    public String showMyAccountPage(Model model, Authentication authentication) {
        UserEntity user = signupRepository.findByEmail(authentication.getName()).get();

        List<BookingViewModel> packageBookings = bookingService.getBookingsByUserId(user.getId()).stream()
            .map(booking -> {
                PackageEntity pkg = packageRepository.findById(booking.getPackageId()).orElse(null);
                return new BookingViewModel(booking, pkg);
            })
            .collect(Collectors.toList());
        
      
        List<FlightBookingViewModel> flightBookings = flightBookingRepository.findByUserId(user.getId()).stream()
            .map(booking -> {
                
                Flight flight = (booking.getFlightId() != null) 
                    ? flightRepository.findById(booking.getFlightId()).orElse(null) 
                    : null;
                return new FlightBookingViewModel(booking, flight);
            })
            .collect(Collectors.toList());

        List<TrainBooking> trainBookings = trainBookingRepository.findByUserId(user.getId());

        model.addAttribute("packageBookings", packageBookings);
        model.addAttribute("flightBookings", flightBookings);
        model.addAttribute("trainBookings", trainBookings);
        
        return "my-account";
    }

   
    @PostMapping("/my-account/bookings/delete/{id}")
    public String deleteBooking(@PathVariable("id") Long bookingId, Authentication authentication) {
        UserEntity user = signupRepository.findByEmail(authentication.getName()).get();
        BookingEntity booking = bookingService.getBookingById(bookingId);
        if (booking != null && booking.getUserId().equals(user.getId())) {
            bookingService.deleteBooking(bookingId);
        }
        return "redirect:/my-account";
    }
}