package com.ecommerce.recommendation.service.impl;

import com.ecommerce.recommendation.dto.RecommendationResponse;
import com.ecommerce.recommendation.entity.UserPreference;
import com.ecommerce.recommendation.repository.UserPreferenceRepository;
import com.ecommerce.recommendation.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RecommendationServiceImpl implements RecommendationService {

    private final UserPreferenceRepository userPreferenceRepository;

    @Override
    public RecommendationResponse getRecommendationsForUser(String userId) {
        log.info("Getting recommendations for user: {}", userId);
        
        List<UserPreference> userPreferences = userPreferenceRepository.findTopPreferencesByUserId(userId);
        
        if (userPreferences.isEmpty()) {
            return new RecommendationResponse(
                userId,
                List.of(),
                List.of(),
                "No preferences found for this user. Start searching and adding items to wishlist to get personalized recommendations!"
            );
        }
        
        List<RecommendationResponse.CategoryRecommendation> topCategories = userPreferences.stream()
                .limit(5)
                .map(pref -> new RecommendationResponse.CategoryRecommendation(
                    pref.getCategory(),
                    pref.getSearchCount() + pref.getWishlistCount(),
                    pref.getSearchCount(),
                    pref.getWishlistCount()
                ))
                .collect(Collectors.toList());
        
        // For now, we'll return empty brand recommendations
        // This can be enhanced to include brand-specific logic
        List<RecommendationResponse.BrandRecommendation> topBrands = List.of();
        
        return new RecommendationResponse(
            userId,
            topCategories,
            topBrands,
            "Personalized recommendations based on your search and wishlist activity"
        );
    }

    @Override
    public RecommendationResponse getRecommendationsByCategory(String category) {
        log.info("Getting recommendations for category: {}", category);
        
        // This would typically involve more complex logic to find similar categories
        // or products within the same category
        return new RecommendationResponse(
            "category-based",
            List.of(new RecommendationResponse.CategoryRecommendation(category, 1, 0, 0)),
            List.of(),
            "Recommendations based on category: " + category
        );
    }

    @Override
    public RecommendationResponse getRecommendationsByBrand(String brand) {
        log.info("Getting recommendations for brand: {}", brand);
        
        // This would typically involve more complex logic to find similar brands
        // or products from the same brand
        return new RecommendationResponse(
            "brand-based",
            List.of(),
            List.of(new RecommendationResponse.BrandRecommendation(brand, 1, 0, 0)),
            "Recommendations based on brand: " + brand
        );
    }
}
