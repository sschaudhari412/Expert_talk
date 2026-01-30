package com.experttalk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.experttalk.dto.ExpertPackageRequest;
import com.experttalk.dto.ExpertPackageResponse;
import com.experttalk.entity.ExpertPackage;
import com.experttalk.entity.ExpertProfile;
import com.experttalk.repository.ExpertPackageRepository;
import com.experttalk.repository.ExpertProfileRepository;

@Service
public class ExpertPackageService {

    private final ExpertPackageRepository expertPackageRepository;
    private final ExpertProfileRepository expertProfileRepository;

    public ExpertPackageService(
            ExpertPackageRepository expertPackageRepository,
            ExpertProfileRepository expertProfileRepository) {
        this.expertPackageRepository = expertPackageRepository;
        this.expertProfileRepository = expertProfileRepository;
    }

    // ===================== CREATE =====================

    public ExpertPackageResponse createPackage(Long userId, ExpertPackageRequest request) {

        ExpertProfile profile = expertProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Expert profile not found"));

        if (!profile.isVerified() || !profile.isActive()) {
            throw new RuntimeException("Expert profile not approved");
        }

        ExpertPackage pkg = new ExpertPackage();
        pkg.setExpertProfile(profile);
        pkg.setTitle(request.getTitle());
        pkg.setDescription(request.getDescription());
        pkg.setPrice(request.getPrice());
        pkg.setDurationMinutes(request.getDurationMinutes());
        pkg.setActive(true);

        return mapToResponse(expertPackageRepository.save(pkg));
    }

    // ===================== GET MY PACKAGES =====================

    public List<ExpertPackageResponse> getMyPackages(Long userId) {

        ExpertProfile profile = expertProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Expert profile not found"));

        return expertPackageRepository.findByExpertProfile(profile)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // ===================== UPDATE =====================

    public ExpertPackageResponse updatePackage(
            Long userId, Long packageId, ExpertPackageRequest request) {

        ExpertProfile profile = expertProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Expert profile not found"));

        ExpertPackage pkg = expertPackageRepository.findById(packageId)
                .orElseThrow(() -> new RuntimeException("Package not found"));

        if (!pkg.getExpertProfile().getId().equals(profile.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        pkg.setTitle(request.getTitle());
        pkg.setDescription(request.getDescription());
        pkg.setPrice(request.getPrice());
        pkg.setDurationMinutes(request.getDurationMinutes());

        return mapToResponse(expertPackageRepository.save(pkg));
    }

    // ===================== ENABLE / DISABLE =====================

    public void setPackageStatus(Long userId, Long packageId, boolean active) {

        ExpertProfile profile = expertProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Expert profile not found"));

        ExpertPackage pkg = expertPackageRepository.findById(packageId)
                .orElseThrow(() -> new RuntimeException("Package not found"));

        if (!pkg.getExpertProfile().getId().equals(profile.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        pkg.setActive(active);
        expertPackageRepository.save(pkg);
    }

    // ===================== MAPPER =====================

    private ExpertPackageResponse mapToResponse(ExpertPackage pkg) {
        return new ExpertPackageResponse(
                pkg.getId(),
                pkg.getTitle(),
                pkg.getDescription(),
                pkg.getPrice(),
                pkg.getDurationMinutes(),
                pkg.isActive()
        );
    }
}
