package com.cabbooking.controller;

import com.cabbooking.entity.Payment;
import com.cabbooking.entity.Booking;
import com.cabbooking.entity.User;
import com.cabbooking.service.PaymentService;
import com.cabbooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
@RequestMapping("/payment")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @Autowired
    private BookingService bookingService;
    
    @GetMapping("/new/{bookingId}")
    public String newPayment(@PathVariable Long bookingId, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        Optional<Booking> bookingOpt = bookingService.getBookingById(bookingId);
        if (bookingOpt.isEmpty()) {
            return "redirect:/booking/history";
        }
        
        Booking booking = bookingOpt.get();
        
        // Check if user owns this booking
        if (!booking.getUser().getId().equals(user.getId())) {
            return "redirect:/booking/history";
        }
        
        // Check if booking is completed
        if (booking.getStatus() != Booking.Status.COMPLETED) {
            return "redirect:/booking/history";
        }
        
        // Check if payment already exists
        Optional<Payment> existingPayment = paymentService.getPaymentByBooking(booking);
        if (existingPayment.isPresent()) {
            return "redirect:/payment/status/" + existingPayment.get().getId();
        }
        
        model.addAttribute("booking", booking);
        model.addAttribute("paymentMethods", Payment.PaymentMethod.values());
        
        return "payment/new";
    }
    
    @PostMapping("/create")
    public String createPayment(@RequestParam Long bookingId, 
                               @RequestParam Payment.PaymentMethod paymentMethod,
                               HttpSession session, 
                               RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        try {
            Payment payment = paymentService.createPayment(bookingId, paymentMethod);
            redirectAttributes.addFlashAttribute("success", "Payment initiated successfully!");
            return "redirect:/payment/process/" + payment.getId();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error creating payment: " + e.getMessage());
            return "redirect:/booking/history";
        }
    }
    
    @GetMapping("/process/{paymentId}")
    public String processPayment(@PathVariable Long paymentId, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        Optional<Payment> paymentOpt = paymentService.getPaymentById(paymentId);
        if (paymentOpt.isEmpty()) {
            return "redirect:/booking/history";
        }
        
        Payment payment = paymentOpt.get();
        
        // Check if user owns this payment
        if (!payment.getBooking().getUser().getId().equals(user.getId())) {
            return "redirect:/booking/history";
        }
        
        model.addAttribute("payment", payment);
        
        return "payment/process";
    }
    
    @PostMapping("/confirm/{paymentId}")
    public String confirmPayment(@PathVariable Long paymentId, 
                                HttpSession session, 
                                RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        try {
            Payment payment = paymentService.processPayment(paymentId);
            
            if (payment.getStatus() == Payment.PaymentStatus.COMPLETED) {
                redirectAttributes.addFlashAttribute("success", "Payment completed successfully!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Payment failed. Please try again.");
            }
            
            return "redirect:/payment/status/" + paymentId;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error processing payment: " + e.getMessage());
            return "redirect:/booking/history";
        }
    }
    
    @GetMapping("/status/{paymentId}")
    public String paymentStatus(@PathVariable Long paymentId, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        Optional<Payment> paymentOpt = paymentService.getPaymentById(paymentId);
        if (paymentOpt.isEmpty()) {
            return "redirect:/booking/history";
        }
        
        Payment payment = paymentOpt.get();
        
        // Check if user owns this payment
        if (!payment.getBooking().getUser().getId().equals(user.getId())) {
            return "redirect:/booking/history";
        }
        
        model.addAttribute("payment", payment);
        
        return "payment/status";
    }
}