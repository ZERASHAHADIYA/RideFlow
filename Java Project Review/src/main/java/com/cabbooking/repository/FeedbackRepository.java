package com.cabbooking.repository;

import com.cabbooking.entity.Feedback;
import com.cabbooking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    Optional<Feedback> findByBooking(Booking booking);
}