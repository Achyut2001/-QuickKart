package com.userservice.controller;

import com.userservice.config.WishlistClient;
import com.userservice.dto.WishListDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth/test")
public class TestController {

    @Autowired
    private WishlistClient wishlistClient;

    @GetMapping("/wishlist/{userId}")
    public ResponseEntity<List<WishListDTO>> testGetWishlist(
            @PathVariable Integer userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("Username: " + auth.getName());
        System.out.println("Authorities: " + auth.getAuthorities());

        return wishlistClient.getUserWishlist(userId, page, size);
    }

}
