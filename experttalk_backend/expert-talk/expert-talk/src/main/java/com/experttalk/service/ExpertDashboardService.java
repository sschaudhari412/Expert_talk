package com.experttalk.service;

import org.springframework.stereotype.Service;

import com.experttalk.dto.ExpertDashboardResponse;
import com.experttalk.enums.SessionStatus;
import com.experttalk.repository.RatingRepository;
import com.experttalk.repository.SessionRepository;

@Service
public class ExpertDashboardService {

    private final RatingRepository ratingRepository;
    private final SessionRepository sessionRepository;

    public ExpertDashboardService(
            RatingRepository ratingRepository,
            SessionRepository sessionRepository) {

        this.ratingRepository = ratingRepository;
        this.sessionRepository = sessionRepository;
    }

    public ExpertDashboardResponse getDashboard(Long expertId) {

        Double avgRating =
                ratingRepository.getAverageRating(expertId);

        long totalRatings =
                ratingRepository.getTotalRatings(expertId);

        long completedSessions =
                sessionRepository.countByExpertAndStatus(
                        expertId,
                        SessionStatus.COMPLETED
                );

        ExpertDashboardResponse response =
                new ExpertDashboardResponse();

        response.setAverageRating(
                avgRating != null ? avgRating : 0.0
        );
        response.setTotalRatings(totalRatings);
        response.setCompletedSessions(completedSessions);

        return response;
    }
}
