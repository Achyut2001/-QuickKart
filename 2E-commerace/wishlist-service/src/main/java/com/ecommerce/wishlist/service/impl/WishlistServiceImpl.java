package com.ecommerce.wishlist.service.impl;

import com.ecommerce.wishlist.dto.WishlistRequest;
import com.ecommerce.wishlist.dto.WishlistResponse;
import com.ecommerce.wishlist.entity.Wishlist;
import com.ecommerce.wishlist.exception.WishlistItemAlreadyExistsException;
import com.ecommerce.wishlist.repository.WishlistRepository;
import com.ecommerce.wishlist.service.KafkaProducerService;
import com.ecommerce.wishlist.service.WishlistService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class WishlistServiceImpl implements WishlistService {

    private final WishlistRepository wishlistRepository;
    private final KafkaProducerService kafkaProducerService;

    @Override
    public WishlistResponse addToWishlist(Long userId, WishlistRequest request) {
        if (isProductInWishlist(userId, request.getProductId())) {
            throw new WishlistItemAlreadyExistsException("Product already exists in wishlist");
        }

        Wishlist wishlist = new Wishlist();
        wishlist.setUserId(userId);
        wishlist.setProductId(request.getProductId());
        wishlist.setProductName(request.getProductName());
        wishlist.setProductPrice(request.getProductPrice());

        Wishlist savedWishlist = wishlistRepository.save(wishlist);
        log.info("Added product {} to wishlist for user {}", request.getProductId(), userId);

        // Publish Kafka event
        String event = String.format("{\"userId\":%d,\"productId\":%d,\"action\":\"ADDED\"}", userId, request.getProductId());
        kafkaProducerService.publishWishlistChangedEvent(event);

        return convertToResponse(savedWishlist);
    }

    @Override
    public void removeFromWishlist(Long userId, Long productId) {
        wishlistRepository.deleteByUserIdAndProductId(userId, productId);
        log.info("Removed product {} from wishlist for user {}", productId, userId);

        // Publish Kafka event
        String event = String.format("{\"userId\":%d,\"productId\":%d,\"action\":\"REMOVED\"}", userId, productId);
        kafkaProducerService.publishWishlistChangedEvent(event);
    }

    @Override
    public List<WishlistResponse> getUserWishlist(Long userId) {
        List<Wishlist> wishlists = wishlistRepository.findByUserId(userId);
        return wishlists.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public boolean isProductInWishlist(Long userId, Long productId) {
        return wishlistRepository.existsByUserIdAndProductId(userId, productId);
    }

    private WishlistResponse convertToResponse(Wishlist wishlist) {
        return new WishlistResponse(
                wishlist.getId(),
                wishlist.getUserId(),
                wishlist.getProductId(),
                wishlist.getProductName(),
                wishlist.getProductPrice(),
                wishlist.getAddedAt()
        );
    }
}
