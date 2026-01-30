package com.experttalk.entity;

import java.time.LocalDateTime;

import com.experttalk.enums.SessionStatus;

import jakarta.persistence.*;

@Entity
@Table(name = "sessions")
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // USER booking the session
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // EXPERT conducting the session
    @ManyToOne
    @JoinColumn(name = "expert_id", nullable = false)
    private User expert;

    // Package selected
    @ManyToOne
    @JoinColumn(name = "package_id", nullable = false)
    private ExpertPackage expertPackage;

    @Column(nullable = false)
    private double price;

    @Column(nullable = false)
    private int durationMinutes;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SessionStatus status;

    public Session() {}

    // getters & setters

    public Long getId() { return id; }
    public User getUser() { return user; }
    public User getExpert() { return expert; }
    public ExpertPackage getExpertPackage() { return expertPackage; }
    public double getPrice() { return price; }
    public int getDurationMinutes() { return durationMinutes; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public SessionStatus getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setExpert(User expert) { this.expert = expert; }
    public void setExpertPackage(ExpertPackage expertPackage) { this.expertPackage = expertPackage; }
    public void setPrice(double price) { this.price = price; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public void setStatus(SessionStatus status) { this.status = status; }
}
