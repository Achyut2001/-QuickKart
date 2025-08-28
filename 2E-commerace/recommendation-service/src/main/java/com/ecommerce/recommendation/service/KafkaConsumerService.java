package com.ecommerce.recommendation.service;

import com.ecommerce.recommendation.entity.UserPreference;
import com.ecommerce.recommendation.repository.UserPreferenceRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaConsumerService {

    private final UserPreferenceRepository userPreferenceRepository;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "${kafka.topics.search-event}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeSearchEvent(String message) {
        try {
            log.info("Received search event: {}", message);
            JsonNode jsonNode = objectMapper.readTree(message);
            
            // Extract search information (this would need to be enhanced based on actual event structure)
            String query = jsonNode.get("query") != null ? jsonNode.get("query").asText() : "";
            String category = jsonNode.get("category") != null ? jsonNode.get("category").asText() : "";
            String brand = jsonNode.get("brand") != null ? jsonNode.get("brand").asText() : "";
            
            // For now, we'll use a default user ID - in real implementation, this should come from the event
            String userId = "default-user";
            
            if (!category.isEmpty()) {
                updateUserPreference(userId, category, brand, true, false);
            }
            
            log.info("Processed search event for user: {}, category: {}", userId, category);
            
        } catch (Exception e) {
            log.error("Error processing search event: {}", message, e);
        }
    }

    @KafkaListener(topics = "${kafka.topics.wishlist-changed}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeWishlistEvent(String message) {
        try {
            log.info("Received wishlist event: {}", message);
            JsonNode jsonNode = objectMapper.readTree(message);
            
            // Extract wishlist information (this would need to be enhanced based on actual event structure)
            String userId = jsonNode.get("userId") != null ? jsonNode.get("userId").asText() : "default-user";
            String productId = jsonNode.get("productId") != null ? jsonNode.get("productId").asText() : "";
            String category = jsonNode.get("category") != null ? jsonNode.get("category").asText() : "";
            String brand = jsonNode.get("brand") != null ? jsonNode.get("brand").asText() : "";
            
            if (!category.isEmpty()) {
                updateUserPreference(userId, category, brand, false, true);
            }
            
            log.info("Processed wishlist event for user: {}, category: {}", userId, category);
            
        } catch (Exception e) {
            log.error("Error processing wishlist event: {}", message, e);
        }
    }

    private void updateUserPreference(String userId, String category, String brand, boolean isSearch, boolean isWishlist) {
        Optional<UserPreference> existingPreference = userPreferenceRepository
                .findByUserIdAndCategory(userId, category);
        
        UserPreference preference;
        if (existingPreference.isPresent()) {
            preference = existingPreference.get();
            if (isSearch) {
                preference.setSearchCount(preference.getSearchCount() + 1);
            }
            if (isWishlist) {
                preference.setWishlistCount(preference.getWishlistCount() + 1);
            }
        } else {
            preference = new UserPreference();
            preference.setUserId(userId);
            preference.setCategory(category);
            preference.setBrand(brand);
            preference.setSearchCount(isSearch ? 1 : 0);
            preference.setWishlistCount(isWishlist ? 1 : 0);
        }
        
        userPreferenceRepository.save(preference);
    }
}
