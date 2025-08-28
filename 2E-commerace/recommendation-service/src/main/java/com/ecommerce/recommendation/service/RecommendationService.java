package com.ecommerce.recommendation.service;

import com.ecommerce.recommendation.dto.RecommendationResponse;

public interface RecommendationService {

    RecommendationResponse getRecommendationsForUser(String userId);
    
    RecommendationResponse getRecommendationsByCategory(String category);
    
    RecommendationResponse getRecommendationsByBrand(String brand);
}
