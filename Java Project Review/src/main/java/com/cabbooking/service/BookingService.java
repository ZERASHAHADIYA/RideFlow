package com.cabbooking.service;

import com.cabbooking.entity.Booking;
import com.cabbooking.entity.User;
import com.cabbooking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private UserService userService;
    
    public Booking createBooking(Booking booking) {
        // Calculate fare based on distance (simplified calculation)
        double baseFare = 50.0;
        double perKmRate = 15.0;
        double calculatedFare = baseFare + (booking.getDistance() * perKmRate);
        booking.setFare(calculatedFare);
        
        return bookingRepository.save(booking);
    }
    
    public List<Booking> getUserBookings(User user) {
        return bookingRepository.findByUser(user);
    }
    
    public List<Booking> getDriverBookings(User driver) {
        return bookingRepository.findByDriver(driver);
    }
    
    public List<Booking> getPendingBookings() {
        return bookingRepository.findByStatus(Booking.Status.PENDING);
    }
    
    public Optional<Booking> findById(Long id) {
        return bookingRepository.findById(id);
    }
    
    public Booking updateBooking(Booking booking) {
        return bookingRepository.save(booking);
    }
    
    public Booking assignDriver(Long bookingId, Long driverId) {
        Optional<Booking> bookingOpt = findById(bookingId);
        Optional<User> driverOpt = userService.findAllUsers().stream()
                .filter(u -> u.getId().equals(driverId) && u.getRole() == User.Role.DRIVER)
                .findFirst();
        
        if (bookingOpt.isPresent() && driverOpt.isPresent()) {
            Booking booking = bookingOpt.get();
            booking.setDriver(driverOpt.get());
            booking.setStatus(Booking.Status.ACCEPTED);
            return updateBooking(booking);
        }
        return null;
    }
}