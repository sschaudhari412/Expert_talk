package com.experttalk.service;

import org.springframework.stereotype.Service;

import com.experttalk.dto.AdminDashboardResponse;
import com.experttalk.entity.*;
import com.experttalk.enums.SessionStatus;
import com.experttalk.repository.*;

@Service
public class AdminDashboardService {

    private final UserRepository userRepository;
    private final ExpertProfileRepository expertProfileRepository;
    private final SessionRepository sessionRepository;
    private final RatingRepository ratingRepository;

    public AdminDashboardService(
            UserRepository userRepository,
            ExpertProfileRepository expertProfileRepository,
            SessionRepository sessionRepository,
            RatingRepository ratingRepository) {

        this.userRepository = userRepository;
        this.expertProfileRepository = expertProfileRepository;
        this.sessionRepository = sessionRepository;
        this.ratingRepository = ratingRepository;
    }

    // ===================== DASHBOARD METRICS =====================

    public AdminDashboardResponse getDashboardStats() {

        AdminDashboardResponse response = new AdminDashboardResponse();

        // 👥 USERS
        response.setTotalUsers(
                userRepository.countByRole(Role.USER)
        );

        response.setTotalExperts(
                userRepository.countByRole(Role.EXPERT)
        );

        // ✅ VERIFIED EXPERTS
        response.setVerifiedExperts(
                expertProfileRepository.countByVerifiedTrue()
        );

        // 📅 SESSIONS
        response.setTotalSessions(
                sessionRepository.count()
        );

        response.setCompletedSessions(
                sessionRepository.countByStatus(SessionStatus.COMPLETED)
        );

        // 💰 REVENUE
        response.setTotalRevenue(
                sessionRepository.getTotalRevenue()
        );

        // ⭐ RATINGS
        response.setAverageRating(
                ratingRepository.getPlatformAverageRating()
        );

        return response;
    }
}
