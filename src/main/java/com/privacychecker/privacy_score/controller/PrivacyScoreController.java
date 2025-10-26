package com.privacychecker.privacy_score.controller;

import com.privacychecker.privacy_score.dto.PrivacyCheckRequest;
import com.privacychecker.privacy_score.dto.PrivacyScoreResponse;
import com.privacychecker.privacy_score.service.PrivacyScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/privacy")
@CrossOrigin(origins = "*")
public class PrivacyScoreController {
    
    @Autowired
    private PrivacyScoreService privacyScoreService;
    
    @PostMapping("/check")
    public ResponseEntity<PrivacyScoreResponse> checkPrivacy(@RequestBody PrivacyCheckRequest request) {
        try {
            PrivacyScoreResponse response = privacyScoreService.calculatePrivacyScore(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Privacy Score API is running!");
    }
}
