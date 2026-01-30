package com.experttalk.dto;

public class ExpertSummaryResponse {

    private Long expertId;
    private String name;
    private String category;
    private int experienceYears;
    private String languages;
    private double ratePerMinute;
    private double rating; // future ready

    public ExpertSummaryResponse() {}

    public ExpertSummaryResponse(
            Long expertId,
            String name,
            String category,
            int experienceYears,
            String languages,
            double ratePerMinute,
            double rating) {

        this.expertId = expertId;
        this.name = name;
        this.category = category;
        this.experienceYears = experienceYears;
        this.languages = languages;
        this.ratePerMinute = ratePerMinute;
        this.rating = rating;
    }

    public Long getExpertId() { return expertId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getExperienceYears() { return experienceYears; }
    public String getLanguages() { return languages; }
    public double getRatePerMinute() { return ratePerMinute; }
    public double getRating() { return rating; }

    public void setExpertId(Long expertId) { this.expertId = expertId; }
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }
    public void setLanguages(String languages) { this.languages = languages; }
    public void setRatePerMinute(double ratePerMinute) { this.ratePerMinute = ratePerMinute; }
    public void setRating(double rating) { this.rating = rating; }
}
