package com.tdit.feignclient;

import com.tdit.ClientApp.FeignConfig;
import com.tdit.model.Product;
import com.tdit.model.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "WISHLIST-SERVICE")//, configuration = FeignConfig.class
public interface WishlistFeignClient {

    //    @GetMapping("/wishlist/items")
    /*@GetMapping("/wishlist/user/{userId}")
    UserDto getWishlistItems(@PathVariable int id);
    UserDto getUserById(UserDto user);*/


    @GetMapping("/wishlist/user/{userId}")
    List<Product> getWishlistItems(@PathVariable("userId") int userId);
}
