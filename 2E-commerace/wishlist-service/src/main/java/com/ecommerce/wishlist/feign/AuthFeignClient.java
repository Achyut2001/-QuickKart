package com.ecommerce.wishlist.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "auth-service")
public interface AuthFeignClient {

    @PostMapping("/api/auth/validate")
    Boolean validateToken(@RequestParam("token") String token);

    @GetMapping("/api/auth/user/token")
    String getUsernameFromToken(@RequestParam("token") String token);
}
