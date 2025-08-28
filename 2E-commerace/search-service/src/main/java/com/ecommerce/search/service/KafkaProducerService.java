package com.ecommerce.search.service;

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

    @Value("${kafka.topics.search-event}")
    private String searchEventTopic;

    public void publishSearchEvent(String event) {
        try {
            kafkaTemplate.send(searchEventTopic, event);
            log.info("Published search event: {}", event);
        } catch (Exception e) {
            log.error("Error publishing search event: {}", e.getMessage(), e);
        }
    }
}
