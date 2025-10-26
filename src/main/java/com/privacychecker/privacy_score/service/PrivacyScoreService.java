package com.privacychecker.privacy_score.service;

import com.privacychecker.privacy_score.dto.PrivacyCheckRequest;
import com.privacychecker.privacy_score.dto.PrivacyScoreResponse;
import com.privacychecker.privacy_score.model.PrivacyScore;
import com.privacychecker.privacy_score.repository.PrivacyScoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PrivacyScoreService {
    
    @Autowired
    private PrivacyScoreRepository repository;
    
    public PrivacyScoreResponse calculatePrivacyScore(PrivacyCheckRequest request) {
        int totalScore = 0;
        List<String> recommendations = new ArrayList<>();
        
        // 1. Password Strength Analysis (40 points)
        int passwordScore = analyzePassword(request.getPassword(), recommendations);
        totalScore += passwordScore;
        
        // 2. Email Privacy Analysis (30 points)
        int emailScore = analyzeEmail(request.getEmail(), recommendations);
        totalScore += emailScore;
        
        // 3. Username Privacy Analysis (30 points)
        int usernameScore = analyzeUsername(request.getUsername(), recommendations);
        totalScore += usernameScore;
        
        // Determine risk level
        String riskLevel = determineRiskLevel(totalScore);
        
        // Save to database
        PrivacyScore privacyScore = new PrivacyScore(
            request.getUsername(),
            request.getEmail(),
            totalScore,
            riskLevel,
            String.join("; ", recommendations)
        );
        repository.save(privacyScore);
        
        // Return response
        return new PrivacyScoreResponse(
            totalScore,
            riskLevel,
            String.join("; ", recommendations)
        );
    }
    
    private int analyzePassword(String password, List<String> recommendations) {
        int score = 0;
        
        if (password == null || password.isEmpty()) {
            recommendations.add("Password is required");
            return 0;
        }
        
        // Length check (15 points)
        if (password.length() >= 12) {
            score += 15;
        } else if (password.length() >= 8) {
            score += 10;
            recommendations.add("Use a longer password (12+ characters)");
        } else {
            score += 5;
            recommendations.add("Password is too short (use 12+ characters)");
        }
        
        // Complexity checks (25 points total)
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasLower = password.matches(".*[a-z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*");
        
        if (hasUpper) score += 6;
        else recommendations.add("Add uppercase letters to your password");
        
        if (hasLower) score += 6;
        else recommendations.add("Add lowercase letters to your password");
        
        if (hasDigit) score += 6;
        else recommendations.add("Add numbers to your password");
        
        if (hasSpecial) score += 7;
        else recommendations.add("Add special characters (!@#$%^&*) to your password");
        
        return score;
    }
    
    private int analyzeEmail(String email, List<String> recommendations) {
        int score = 0;
        
        if (email == null || email.isEmpty()) {
            recommendations.add("Email is required");
            return 0;
        }
        
        // Basic email validation
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            recommendations.add("Invalid email format");
            return 0;
        }
        
        // Check for privacy-focused email providers (10 points)
        String[] privacyProviders = {"protonmail", "tutanota", "mailfence", "posteo"};
        for (String provider : privacyProviders) {
            if (email.toLowerCase().contains(provider)) {
                score += 10;
                break;
            }
        }
        
        if (score == 0) {
            recommendations.add("Consider using a privacy-focused email provider (ProtonMail, Tutanota)");
        }
        
        // Check for personal information in email (10 points)
        String localPart = email.split("@")[0].toLowerCase();
        if (!containsPersonalInfo(localPart)) {
            score += 10;
        } else {
            recommendations.add("Avoid using personal information (name, birthdate) in your email");
        }
        
        // Plus addressing support (10 points)
        if (email.contains("+")) {
            score += 10;
        } else {
            recommendations.add("Use email aliases (e.g., yourname+service@example.com) for different services");
        }
        
        return score;
    }
    
    private int analyzeUsername(String username, List<String> recommendations) {
        int score = 0;
        
        if (username == null || username.isEmpty()) {
            recommendations.add("Username is required");
            return 0;
        }
        
        // Length check (10 points)
        if (username.length() >= 8) {
            score += 10;
        } else {
            recommendations.add("Use a longer username (8+ characters)");
            score += 5;
        }
        
        // Check for personal information (10 points)
        if (!containsPersonalInfo(username.toLowerCase())) {
            score += 10;
        } else {
            recommendations.add("Avoid using personal information in your username");
        }
        
        // Uniqueness check (10 points)
        if (username.matches(".*\\d.*") || username.matches(".*[_\\-].*")) {
            score += 10;
        } else {
            recommendations.add("Add numbers or special characters to make username more unique");
        }
        
        return score;
    }
    
    private boolean containsPersonalInfo(String text) {
        // Common personal info patterns
        String[] personalPatterns = {
            "john", "jane", "smith", "admin", "user", "test",
            "19\\d{2}", "20\\d{2}", // Years
            "\\d{4}" // Potential birthdates
        };
        
        for (String pattern : personalPatterns) {
            if (text.matches(".*" + pattern + ".*")) {
                return true;
            }
        }
        return false;
    }
    
    private String determineRiskLevel(int score) {
        if (score >= 70) {
            return "Low";
        } else if (score >= 40) {
            return "Medium";
        } else {
            return "High";
        }
    }
}
