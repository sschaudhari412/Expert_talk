package com.experttalk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.experttalk.dto.ExpertSummaryResponse;
import com.experttalk.entity.ExpertProfile;
import com.experttalk.repository.ExpertProfileRepository;

@Service
public class UserExpertDiscoveryService {

    private final ExpertProfileRepository expertProfileRepository;

    public UserExpertDiscoveryService(ExpertProfileRepository expertProfileRepository) {
        this.expertProfileRepository = expertProfileRepository;
    }

    // ===================== ALL EXPERTS =====================

    public List<ExpertSummaryResponse> getAllExperts() {
        return expertProfileRepository
                .findByVerifiedTrueAndActiveTrue()
                .stream()
                .map(this::mapToSummary)
                .toList();
    }

    // ===================== BY CATEGORY =====================

    public List<ExpertSummaryResponse> getExpertsByCategory(Long categoryId) {
        return expertProfileRepository
                .findByCategoryIdAndVerifiedTrueAndActiveTrue(categoryId)
                .stream()
                .map(this::mapToSummary)
                .toList();
    }

    // ===================== MAPPER =====================

    private ExpertSummaryResponse mapToSummary(ExpertProfile profile) {
        return new ExpertSummaryResponse(
                profile.getId(),
                profile.getUser().getName(),
                profile.getCategory().getName(),
                profile.getExperienceYears(),
                profile.getLanguages(),
                profile.getRatePerMinute(),
                0.0 // rating placeholder
        );
    }
}
