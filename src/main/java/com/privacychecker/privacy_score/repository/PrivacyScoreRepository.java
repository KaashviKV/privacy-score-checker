package com.privacychecker.privacy_score.repository;

import com.privacychecker.privacy_score.model.PrivacyScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrivacyScoreRepository extends JpaRepository<PrivacyScore, Long> {
    
    // Find all scores by email
    List<PrivacyScore> findByEmail(String email);
    
    // Find all scores by username
    List<PrivacyScore> findByUsername(String username);
    
    // Find all scores by risk level
    List<PrivacyScore> findByRiskLevel(String riskLevel);
    
    // Find all scores ordered by score (descending)
    List<PrivacyScore> findAllByOrderByScoreDesc();
}
