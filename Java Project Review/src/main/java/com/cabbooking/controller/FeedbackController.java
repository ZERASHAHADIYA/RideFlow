package com.cabbooking.controller;

import com.cabbooking.entity.Feedback;
import com.cabbooking.entity.Booking;
import com.cabbooking.entity.User;
import com.cabbooking.service.FeedbackService;
import com.cabbooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
@RequestMapping("/feedback")
public class FeedbackController {
    
    @Autowired
    private FeedbackService feedbackService;
    
    @Autowired
    private BookingService bookingService;
    
    @GetMapping("/new/{bookingId}")
    public String newFeedbackPage(@PathVariable Long bookingId, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        Optional<Booking> booking = bookingService.findById(bookingId);
        if (booking.isPresent()) {
            model.addAttribute("booking", booking.get());
            model.addAttribute("feedback", new Feedback());
            return "feedback/new";
        }
        return "redirect:/booking/history";
    }
    
    @PostMapping("/submit")
    public String submitFeedback(@ModelAttribute Feedback feedback, 
                                @RequestParam Long bookingId,
                                HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        Optional<Booking> booking = bookingService.findById(bookingId);
        if (booking.isPresent()) {
            feedback.setBooking(booking.get());
            feedbackService.saveFeedback(feedback);
        }
        
        return "redirect:/booking/history";
    }
    
    @GetMapping("/all")
    public String allFeedback(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getRole() != User.Role.ADMIN) {
            return "redirect:/dashboard";
        }
        
        model.addAttribute("feedbacks", feedbackService.getAllFeedback());
        return "feedback/all";
    }
}