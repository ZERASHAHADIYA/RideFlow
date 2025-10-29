package com.cabbooking.repository;

import com.cabbooking.entity.Booking;
import com.cabbooking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user);
    List<Booking> findByDriver(User driver);
    List<Booking> findByStatus(Booking.Status status);
}