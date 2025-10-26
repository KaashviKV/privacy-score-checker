package com.privacychecker.privacy_score.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "privacy_scores")
public class PrivacyScore {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String username;
    private String email;
    private Integer score;
    private String riskLevel;
    
    @Column(length = 1000)
    private String recommendations;
    
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    // Constructors
    public PrivacyScore() {}
    
    public PrivacyScore(String username, String email, Integer score, 
                       String riskLevel, String recommendations) {
        this.username = username;
        this.email = email;
        this.score = score;
        this.riskLevel = riskLevel;
        this.recommendations = recommendations;
    }
    
    // Getters and Setters
    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public String getUsername() { 
        return username; 
    }
    
    public void setUsername(String username) { 
        this.username = username; 
    }
    
    public String getEmail() { 
        return email; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }
    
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
    
    public LocalDateTime getCreatedAt() { 
        return createdAt; 
    }
    
    public void setCreatedAt(LocalDateTime createdAt) { 
        this.createdAt = createdAt; 
    }
}
