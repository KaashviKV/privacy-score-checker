package com.privacychecker.privacy_score.dto;

public class PrivacyScoreResponse {
    
    private Integer score;
    private String riskLevel;
    private String recommendations;
    
    // Constructors
    public PrivacyScoreResponse() {}
    
    public PrivacyScoreResponse(Integer score, String riskLevel, String recommendations) {
        this.score = score;
        this.riskLevel = riskLevel;
        this.recommendations = recommendations;
    }
    
    // Getters and Setters
    public Integer getScore() {
        return score;
    }
    
    public void setScore(Integer score) {
        this.score = score;
    }
    
    public String getRiskLevel() {
        return riskLevel;
    }
    
    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }
    
    public String getRecommendations() {
        return recommendations;
    }
    
    public void setRecommendations(String recommendations) {
        this.recommendations = recommendations;
    }
}
