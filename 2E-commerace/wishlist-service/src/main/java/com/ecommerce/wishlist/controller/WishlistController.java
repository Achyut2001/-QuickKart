package com.ecommerce.wishlist.controller;

import com.ecommerce.wishlist.dto.WishlistRequest;
import com.ecommerce.wishlist.dto.WishlistResponse;
import com.ecommerce.wishlist.feign.AuthFeignClient;
import com.ecommerce.wishlist.service.WishlistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
@Slf4j
public class WishlistController {

    private final WishlistService wishlistService;
    private final AuthFeignClient authFeignClient;

    @PostMapping("/add")
    public ResponseEntity<WishlistResponse> addToWishlist(
            @RequestHeader("Authorization") String token,
            @Valid @RequestBody WishlistRequest request) {
        
        // Validate JWT token via Feign Client
        String authToken = token.replace("Bearer ", "");
        Boolean isValid = authFeignClient.validateToken(authToken);
        
        if (Boolean.FALSE.equals(isValid)) {
            return ResponseEntity.status(401).build();
        }
        
        // Extract user ID from token
        String username = authFeignClient.getUsernameFromToken(authToken);
        Long userId = extractUserIdFromUsername(username); // This would need proper implementation
        
        log.info("Adding product {} to wishlist for user {}", request.getProductId(), userId);
        WishlistResponse response = wishlistService.addToWishlist(userId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/remove/{productId}")
    public ResponseEntity<Void> removeFromWishlist(
            @RequestHeader("Authorization") String token,
            @PathVariable Long productId) {
        
        // Validate JWT token via Feign Client
        String authToken = token.replace("Bearer ", "");
        Boolean isValid = authFeignClient.validateToken(authToken);
        
        if (Boolean.FALSE.equals(isValid)) {
            return ResponseEntity.status(401).build();
        }
        
        // Extract user ID from token
        String username = authFeignClient.getUsernameFromToken(authToken);
        Long userId = extractUserIdFromUsername(username); // This would need proper implementation
        
        log.info("Removing product {} from wishlist for user {}", productId, userId);
        wishlistService.removeFromWishlist(userId, productId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/user")
    public ResponseEntity<List<WishlistResponse>> getUserWishlist(
            @RequestHeader("Authorization") String token) {
        
        // Validate JWT token via Feign Client
        String authToken = token.replace("Bearer ", "");
        Boolean isValid = authFeignClient.validateToken(authToken);
        
        if (Boolean.FALSE.equals(isValid)) {
            return ResponseEntity.status(401).build();
        }
        
        // Extract user ID from token
        String username = authFeignClient.getUsernameFromToken(authToken);
        Long userId = extractUserIdFromUsername(username); // This would need proper implementation
        
        log.info("Getting wishlist for user {}", userId);
        List<WishlistResponse> wishlist = wishlistService.getUserWishlist(userId);
        return ResponseEntity.ok(wishlist);
    }

    @GetMapping("/check/{productId}")
    public ResponseEntity<Boolean> checkProductInWishlist(
            @RequestHeader("Authorization") String token,
            @PathVariable Long productId) {
        
        // Validate JWT token via Feign Client
        String authToken = token.replace("Bearer ", "");
        Boolean isValid = authFeignClient.validateToken(authToken);
        
        if (Boolean.FALSE.equals(isValid)) {
            return ResponseEntity.status(401).build();
        }
        
        // Extract user ID from token
        String username = authFeignClient.getUsernameFromToken(authToken);
        Long userId = extractUserIdFromUsername(username); // This would need proper implementation
        
        log.info("Checking if product {} is in wishlist for user {}", productId, userId);
        boolean isInWishlist = wishlistService.isProductInWishlist(userId, productId);
        return ResponseEntity.ok(isInWishlist);
    }

    // This is a placeholder - in a real implementation, you'd need to get user ID from the auth service
    private Long extractUserIdFromUsername(String username) {
        // This should call the auth service to get user details
        // For now, returning a placeholder
        return 1L;
    }
}
