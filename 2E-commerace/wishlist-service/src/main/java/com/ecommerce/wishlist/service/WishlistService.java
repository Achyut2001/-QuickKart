package com.ecommerce.wishlist.service;

import com.ecommerce.wishlist.dto.WishlistRequest;
import com.ecommerce.wishlist.dto.WishlistResponse;

import java.util.List;

public interface WishlistService {

    WishlistResponse addToWishlist(Long userId, WishlistRequest request);
    
    void removeFromWishlist(Long userId, Long productId);
    
    List<WishlistResponse> getUserWishlist(Long userId);
    
    boolean isProductInWishlist(Long userId, Long productId);
}
