package com.experttalk.dto;

public class AdminDashboardResponse {

    private long totalUsers;
    private long totalExperts;
    private long verifiedExperts;

    private long totalSessions;
    private long completedSessions;

    private double totalRevenue;
    private double averageRating;

    // getters & setters
    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public long getTotalExperts() {
        return totalExperts;
    }

    public void setTotalExperts(long totalExperts) {
        this.totalExperts = totalExperts;
    }

    public long getVerifiedExperts() {
        return verifiedExperts;
    }

    public void setVerifiedExperts(long verifiedExperts) {
        this.verifiedExperts = verifiedExperts;
    }

    public long getTotalSessions() {
        return totalSessions;
    }

    public void setTotalSessions(long totalSessions) {
        this.totalSessions = totalSessions;
    }

    public long getCompletedSessions() {
        return completedSessions;
    }

    public void setCompletedSessions(long completedSessions) {
        this.completedSessions = completedSessions;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(double averageRating) {
        this.averageRating = averageRating;
    }
}
