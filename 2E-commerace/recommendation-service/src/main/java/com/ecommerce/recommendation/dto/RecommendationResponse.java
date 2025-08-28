package com.ecommerce.recommendation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationResponse {

    private String userId;
    private List<CategoryRecommendation> topCategories;
    private List<BrandRecommendation> topBrands;
    private String message;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CategoryRecommendation {
        private String category;
        private Integer totalScore;
        private Integer searchCount;
        private Integer wishlistCount;
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BrandRecommendation {
        private String brand;
        private Integer totalScore;
        private Integer searchCount;
        private Integer wishlistCount;
    }
}
