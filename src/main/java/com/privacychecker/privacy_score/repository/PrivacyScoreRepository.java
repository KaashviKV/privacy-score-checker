package com.privacychecker.privacy_score.repository;
import com.privacychecker.privacy_score.model.PrivacyScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PrivacyScoreRepository extends JpaRepository<PrivacyScore, Long> {
    List<PrivacyScore> findByEmail(String email);
    List<PrivacyScore> findByUsername(String username);
    List<PrivacyScore> findByRiskLevel(String riskLevel);
    List<PrivacyScore> findAllByOrderByScoreDesc();
}
