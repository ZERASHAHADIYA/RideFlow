package com.cabbooking.service;

import com.cabbooking.entity.Payment;
import com.cabbooking.entity.Booking;
import com.cabbooking.repository.PaymentRepository;
import com.cabbooking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.Optional;

@Service
@Transactional
public class PaymentService {
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
    private BookingRepository bookingRepository;
    
    public Payment createPayment(Long bookingId, Payment.PaymentMethod paymentMethod) {
        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);
        if (bookingOpt.isEmpty()) {
            throw new RuntimeException("Booking not found");
        }
        
        Booking booking = bookingOpt.get();
        if (booking.getStatus() != Booking.Status.COMPLETED) {
            throw new RuntimeException("Cannot process payment for incomplete booking");
        }
        
        // Check if payment already exists
        Optional<Payment> existingPayment = paymentRepository.findByBooking(booking);
        if (existingPayment.isPresent()) {
            return existingPayment.get();
        }
        
        Payment payment = new Payment(booking, booking.getFare(), paymentMethod);
        payment.setTransactionId(generateTransactionId());
        
        return paymentRepository.save(payment);
    }
    
    public Payment processPayment(Long paymentId) {
        Optional<Payment> paymentOpt = paymentRepository.findById(paymentId);
        if (paymentOpt.isEmpty()) {
            throw new RuntimeException("Payment not found");
        }
        
        Payment payment = paymentOpt.get();
        
        // Simulate payment processing
        boolean paymentSuccess = simulatePaymentGateway(payment);
        
        if (paymentSuccess) {
            payment.setStatus(Payment.PaymentStatus.COMPLETED);
            payment.setPaymentTime(LocalDateTime.now());
        } else {
            payment.setStatus(Payment.PaymentStatus.FAILED);
        }
        
        return paymentRepository.save(payment);
    }
    
    public Optional<Payment> getPaymentByBooking(Booking booking) {
        return paymentRepository.findByBooking(booking);
    }
    
    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }
    
    private String generateTransactionId() {
        return "TXN" + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
    }
    
    private boolean simulatePaymentGateway(Payment payment) {
        // Simulate payment processing (90% success rate)
        // In real implementation, integrate with actual payment gateway
        try {
            Thread.sleep(1000); // Simulate processing time
            return Math.random() > 0.1; // 90% success rate
        } catch (InterruptedException e) {
            return false;
        }
    }
}