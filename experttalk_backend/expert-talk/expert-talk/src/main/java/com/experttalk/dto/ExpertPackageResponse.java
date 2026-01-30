package com.experttalk.dto;

public class ExpertPackageResponse {

    private Long id;
    private String title;
    private String description;
    private double price;
    private int durationMinutes;
    private boolean active;

    public ExpertPackageResponse() {}

    public ExpertPackageResponse(
            Long id,
            String title,
            String description,
            double price,
            int durationMinutes,
            boolean active) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.durationMinutes = durationMinutes;
        this.active = active;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public int getDurationMinutes() { return durationMinutes; }
    public boolean isActive() { return active; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(double price) { this.price = price; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    public void setActive(boolean active) { this.active = active; }
}
