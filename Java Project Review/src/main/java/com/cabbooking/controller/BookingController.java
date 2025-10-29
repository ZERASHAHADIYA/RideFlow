package com.cabbooking.controller;

import com.cabbooking.entity.Booking;
import com.cabbooking.entity.User;
import com.cabbooking.service.BookingService;
import com.cabbooking.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/booking")
public class BookingController {
    
    @Autowired
    private BookingService bookingService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/new")
    public String newBookingPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        model.addAttribute("booking", new Booking());
        return "booking/new";
    }
    
    @PostMapping("/create")
    public String createBooking(@ModelAttribute Booking booking, 
                               @RequestParam Double distance,
                               HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        booking.setUser(user);
        booking.setDistance(distance);
        bookingService.createBooking(booking);
        
        model.addAttribute("success", "Booking created successfully!");
        return "redirect:/booking/history";
    }
    
    @GetMapping("/history")
    public String bookingHistory(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        List<Booking> bookings = bookingService.getUserBookings(user);
        model.addAttribute("bookings", bookings);
        return "booking/history";
    }
    
    @GetMapping("/pending")
    public String pendingBookings(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getRole() != User.Role.DRIVER) {
            return "redirect:/dashboard";
        }
        
        List<Booking> pendingBookings = bookingService.getPendingBookings();
        model.addAttribute("bookings", pendingBookings);
        return "booking/pending";
    }
    
    @PostMapping("/accept/{id}")
    public String acceptBooking(@PathVariable Long id, HttpSession session) {
        User driver = (User) session.getAttribute("user");
        if (driver == null || driver.getRole() != User.Role.DRIVER) {
            return "redirect:/login";
        }
        
        bookingService.assignDriver(id, driver.getId());
        return "redirect:/booking/pending";
    }
}