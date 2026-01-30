package com.experttalk.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.experttalk.dto.SessionResponse;
import com.experttalk.entity.*;
import com.experttalk.enums.SessionStatus;
import com.experttalk.repository.*;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;
    private final ExpertPackageRepository packageRepository;
    private final UserRepository userRepository;

    public SessionService(
            SessionRepository sessionRepository,
            ExpertPackageRepository packageRepository,
            UserRepository userRepository) {

        this.sessionRepository = sessionRepository;
        this.packageRepository = packageRepository;
        this.userRepository = userRepository;
    }

    // ===================== BOOK SESSION =====================

    public Session bookSession(Long userId, Long packageId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ExpertPackage expertPackage = packageRepository.findById(packageId)
                .orElseThrow(() -> new RuntimeException("Package not found"));

        if (!expertPackage.isActive()) {
            throw new RuntimeException("Package inactive");
        }

        ExpertProfile profile = expertPackage.getExpertProfile();

        if (!profile.isVerified() || !profile.isActive()) {
            throw new RuntimeException("Expert not available");
        }

        User expert = profile.getUser();

        LocalDateTime start = LocalDateTime.now();
        LocalDateTime end = start.plusMinutes(expertPackage.getDurationMinutes());

        Session session = new Session();
        session.setUser(user);
        session.setExpert(expert);
        session.setExpertPackage(expertPackage);
        session.setPrice(expertPackage.getPrice());
        session.setDurationMinutes(expertPackage.getDurationMinutes());
        session.setStartTime(start);
        session.setEndTime(end);
        session.setStatus(SessionStatus.ACTIVE);

        return sessionRepository.save(session);
    }

    // ===================== ENTITY → DTO =====================

    public SessionResponse mapToResponse(Session session) {

        SessionResponse response = new SessionResponse();
        response.setSessionId(session.getId());
        response.setExpertId(session.getExpert().getId());
        response.setExpertName(session.getExpert().getName());
        response.setPackageTitle(session.getExpertPackage().getTitle());
        response.setDurationMinutes(session.getDurationMinutes());
        response.setPrice(session.getPrice());
        response.setStartTime(session.getStartTime());
        response.setEndTime(session.getEndTime());
        response.setStatus(session.getStatus());

        return response;
    }

    // ===================== SESSION VALIDATION =====================

    public boolean isSessionActive(Session session) {
        return session.getStatus() == SessionStatus.ACTIVE
                && LocalDateTime.now().isBefore(session.getEndTime());
    }

    // ===================== SESSION EXPIRY =====================

    public void expireSession(Session session) {
        session.setStatus(SessionStatus.EXPIRED);
        sessionRepository.save(session);
    }

    // ===================== FETCH =====================

    public Session getSessionById(Long sessionId) {
        return sessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));
    }
}
