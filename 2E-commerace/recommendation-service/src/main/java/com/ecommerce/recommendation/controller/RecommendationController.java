package com.ecommerce.recommendation.controller;

import com.ecommerce.recommendation.dto.RecommendationResponse;
import com.ecommerce.recommendation.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
@Slf4j
public class RecommendationController {

    private final RecommendationService recommendationService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<RecommendationResponse> getRecommendationsForUser(@PathVariable String userId) {
        log.info("Recommendation request received for user: {}", userId);
        RecommendationResponse recommendations = recommendationService.getRecommendationsForUser(userId);
        return ResponseEntity.ok(recommendations);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<RecommendationResponse> getRecommendationsByCategory(@PathVariable String category) {
        log.info("Category recommendation request received: {}", category);
        RecommendationResponse recommendations = recommendationService.getRecommendationsByCategory(category);
        return ResponseEntity.ok(recommendations);
    }

    @GetMapping("/brand/{brand}")
    public ResponseEntity<RecommendationResponse> getRecommendationsByBrand(@PathVariable String brand) {
        log.info("Brand recommendation request received: {}", brand);
        RecommendationResponse recommendations = recommendationService.getRecommendationsByBrand(brand);
        return ResponseEntity.ok(recommendations);
    }
}
