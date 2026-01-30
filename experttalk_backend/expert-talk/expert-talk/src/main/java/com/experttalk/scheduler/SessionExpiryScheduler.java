package com.experttalk.scheduler;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.experttalk.entity.Session;
import com.experttalk.enums.SessionStatus;
import com.experttalk.repository.SessionRepository;

@Component
public class SessionExpiryScheduler {

    private final SessionRepository sessionRepository;

    public SessionExpiryScheduler(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    // Runs every 1 minute
    @Scheduled(fixedRate = 60000)
    public void expireSessions() {

        LocalDateTime now = LocalDateTime.now();

        List<Session> activeSessions =
                sessionRepository.findByStatus(SessionStatus.ACTIVE);

        for (Session session : activeSessions) {
            if (session.getEndTime().isBefore(now)) {
                session.setStatus(SessionStatus.COMPLETED);
                sessionRepository.save(session);
            }
        }
    }
}
