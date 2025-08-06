package com.example.toursandtravels.namotravels;

import com.example.toursandtravels.namotravels.Entity.BookingEntity;
import com.example.toursandtravels.namotravels.Entity.PackageEntity;
import com.example.toursandtravels.namotravels.Entity.UserEntity;
import com.example.toursandtravels.namotravels.Repo.PackageRepository;
import com.example.toursandtravels.namotravels.Repo.SignupRepository;
import com.example.toursandtravels.namotravels.service.BookingService;
import com.example.toursandtravels.namotravels.service.Signupservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

// A simple helper class to combine booking and package details for the UI
class BookingViewModel {
    private BookingEntity bookingDetails;
    private PackageEntity packageDetails;

    public BookingViewModel(BookingEntity bookingDetails, PackageEntity packageDetails) {
        this.bookingDetails = bookingDetails;
        this.packageDetails = packageDetails;
    }

    public BookingEntity getBookingDetails() { return bookingDetails; }
    public PackageEntity getPackageDetails() { return packageDetails; }
}


@Controller
public class HomeController {
	
	@Autowired private Signupservice signupservice;
    @Autowired private BookingService bookingService;
    @Autowired private SignupRepository signupRepository;
    @Autowired private PackageRepository packageRepository;
	
    // --- Page Navigation Mappings ---
	@GetMapping({"/", "/index"})
	public String showIndexPage() { return "index"; }
    
    @GetMapping("/packages")
	public String showPackagesPage(Model model) {
        // This is the crucial part: Fetch all packages from the database
        List<PackageEntity> packages = packageRepository.findAll();
        // Add the list of packages to the model so the HTML page can use it
        model.addAttribute("packages", packages);
	    return "packages";
	}

    @GetMapping("/hotels")
	public String showHotelsPage() { return "hotels"; }
    @GetMapping("/trains")
	public String showTrainsPage() { return "trains"; }
    @GetMapping("/flights")
	public String showFlightsPage() { return "flights"; }

    // --- User Management Mappings ---
	@GetMapping("/login")
    public String showLoginForm() { return "login"; }
	@GetMapping("/signup")
    public String showSignupForm() { return "signup"; }
	
	@PostMapping("/usersignup")
	public String signup(@RequestParam("username") String username,
	                     @RequestParam("email") String email,
	                     @RequestParam("password") String password) {
	    try {
	        UserEntity user = new UserEntity(username, email, password);
	        signupservice.registerUser(user);
	        return "redirect:/login";
	    } catch (Exception e) {
	        e.printStackTrace();
	        return "signup";
	    }
	}

    // --- NEW BOOKING MAPPINGS ---

    @GetMapping("/booking")
    public String showBookingPage(@RequestParam("packageId") Long packageId, Model model) {
        // Find the specific package from the DATABASE to show on the booking page
        packageRepository.findById(packageId).ifPresent(pkg -> {
            model.addAttribute("package", pkg);
        });
        return "booking";
    }

    @PostMapping("/create-booking")
    public String createBooking(@RequestParam("packageId") Long packageId,
                                @RequestParam("travelDate") String travelDate,
                                @RequestParam("numTravelers") int numTravelers,
                                Authentication authentication) {
        
        String userEmail = authentication.getName();
        UserEntity user = signupRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        BookingEntity booking = new BookingEntity();
        booking.setUserId(user.getId());
        booking.setPackageId(packageId);
        booking.setTravelDate(LocalDate.parse(travelDate));
        booking.setNumTravelers(numTravelers);

        bookingService.saveBooking(booking);

        return "redirect:/my-account"; // Redirect to account page after booking
    }

    @GetMapping("/my-account")
    public String showMyAccountPage(Model model, Authentication authentication) {
        String userEmail = authentication.getName();
        UserEntity user = signupRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<BookingEntity> userBookings = bookingService.getBookingsByUserId(user.getId());
        
        // Combine booking details with package details for the view
        List<BookingViewModel> bookingViewModels = userBookings.stream()
            .map(booking -> {
                PackageEntity pkg = packageRepository.findById(booking.getPackageId()).orElse(null);
                return new BookingViewModel(booking, pkg);
            })
            .collect(Collectors.toList());

        model.addAttribute("bookings", bookingViewModels);
        return "my-account";
    }
}
