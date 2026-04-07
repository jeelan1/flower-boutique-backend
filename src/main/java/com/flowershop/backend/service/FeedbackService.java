package com.flowershop.backend.service;

import com.flowershop.backend.entity.Feedback;
import com.flowershop.backend.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired(required = false)
    private EmailService emailService;

    public Feedback saveFeedback(Feedback feedback) {
        if (feedback.getEmail() == null || feedback.getEmail().isBlank())
            throw new RuntimeException("Email is required");
        if (feedback.getReview() == null || feedback.getReview().isBlank())
            throw new RuntimeException("Review message is required");
        if (feedback.getRating() < 1 || feedback.getRating() > 5)
            throw new RuntimeException("Rating must be between 1 and 5");

        Feedback saved = feedbackRepository.save(feedback);

        if (emailService != null) {
            emailService.sendFeedbackNotification(feedback.getEmail(), feedback.getRating(), feedback.getReview());
        }

        return saved;
    }

    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }
}
