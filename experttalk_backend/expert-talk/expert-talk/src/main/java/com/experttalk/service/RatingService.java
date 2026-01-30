package com.experttalk.service;

import org.springframework.stereotype.Service;

import com.experttalk.dto.RatingRequest;
import com.experttalk.dto.RatingResponse;
import com.experttalk.entity.*;
import com.experttalk.enums.SessionStatus;
import com.experttalk.repository.RatingRepository;
import com.experttalk.repository.SessionRepository;

@Service
public class RatingService {

    private final RatingRepository ratingRepository;
    private final SessionRepository sessionRepository;

    public RatingService(
            RatingRepository ratingRepository,
            SessionRepository sessionRepository) {
        this.ratingRepository = ratingRepository;
        this.sessionRepository = sessionRepository;
    }

    public RatingResponse submitRating(User user, RatingRequest request) {

        Session session = sessionRepository.findById(request.getSessionId())
                .orElseThrow(() -> new RuntimeException("Session not found"));

        // 🔐 1. Only session owner can rate
        if (!session.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Not your session");
        }

        // 🔐 2. Session must be COMPLETED
        if (session.getStatus() != SessionStatus.COMPLETED) {
            throw new RuntimeException("Session not completed");
        }

        // 🔐 3. Only one rating per session
        if (ratingRepository.existsBySession(session)) {
            throw new RuntimeException("Rating already submitted");
        }

        Rating rating = new Rating();
        rating.setSession(session);
        rating.setUser(user);
        rating.setExpert(session.getExpert());
        rating.setRating(request.getRating());
        rating.setFeedback(request.getFeedback());

        Rating saved = ratingRepository.save(rating);

        return mapToResponse(saved);
    }

    private RatingResponse mapToResponse(Rating rating) {
        RatingResponse response = new RatingResponse();
        response.setRatingId(rating.getId());
        response.setRating(rating.getRating());
        response.setFeedback(rating.getFeedback());
        response.setExpertName(rating.getExpert().getName());
        response.setCreatedAt(rating.getCreatedAt());
        return response;
    }
}
