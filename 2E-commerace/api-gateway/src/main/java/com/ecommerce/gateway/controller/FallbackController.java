package com.ecommerce.gateway.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/fallback")
@Slf4j
public class FallbackController {

    @GetMapping("/auth")
    public ResponseEntity<Map<String, Object>> authFallback() {
        log.warn("Auth service is down, using fallback");
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Auth service is temporarily unavailable");
        response.put("status", "SERVICE_DOWN");
        response.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.serviceUnavailable().body(response);
    }

    @GetMapping("/wishlist")
    public ResponseEntity<Map<String, Object>> wishlistFallback() {
        log.warn("Wishlist service is down, using fallback");
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Wishlist service is temporarily unavailable");
        response.put("status", "SERVICE_DOWN");
        response.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.serviceUnavailable().body(response);
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchFallback() {
        log.warn("Search service is down, using fallback");
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Search service is temporarily unavailable");
        response.put("status", "SERVICE_DOWN");
        response.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.serviceUnavailable().body(response);
    }

    @GetMapping("/location")
    public ResponseEntity<Map<String, Object>> locationFallback() {
        log.warn("Location service is down, using fallback");
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Location service is temporarily unavailable");
        response.put("status", "SERVICE_DOWN");
        response.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.serviceUnavailable().body(response);
    }

    @GetMapping("/recommendation")
    public ResponseEntity<Map<String, Object>> recommendationFallback() {
        log.warn("Recommendation service is down, using fallback");
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Recommendation service is temporarily unavailable");
        response.put("status", "SERVICE_DOWN");
        response.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.serviceUnavailable().body(response);
    }
}
