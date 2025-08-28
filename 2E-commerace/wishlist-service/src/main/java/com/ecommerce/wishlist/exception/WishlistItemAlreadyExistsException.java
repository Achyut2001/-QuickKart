package com.ecommerce.wishlist.exception;

public class WishlistItemAlreadyExistsException extends RuntimeException {
    
    public WishlistItemAlreadyExistsException(String message) {
        super(message);
    }
    
    public WishlistItemAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}
