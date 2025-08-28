package com.ecommerce.wishlist.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${kafka.topics.wishlist-changed}")
    private String wishlistChangedTopic;

    public void publishWishlistChangedEvent(String event) {
        try {
            kafkaTemplate.send(wishlistChangedTopic, event);
            log.info("Published wishlist changed event: {}", event);
        } catch (Exception e) {
            log.error("Error publishing wishlist changed event: {}", e.getMessage(), e);
        }
    }
}
