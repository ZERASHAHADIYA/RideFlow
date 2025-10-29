package com.cabbooking.service;

import com.cabbooking.entity.Feedback;
import com.cabbooking.entity.Booking;
import com.cabbooking.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FeedbackService {
    
    @Autowired
    private FeedbackRepository feedbackRepository;
    
    public Feedback saveFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }
    
    public Optional<Feedback> findByBooking(Booking booking) {
        return feedbackRepository.findByBooking(booking);
    }
    
    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }
}