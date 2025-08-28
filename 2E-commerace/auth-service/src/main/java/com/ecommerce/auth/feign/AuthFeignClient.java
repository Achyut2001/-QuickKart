package com.ecommerce.auth.feign;

import com.ecommerce.auth.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "auth-service", url = "${auth.service.url:http://localhost:8081}")
public interface AuthFeignClient {

    @GetMapping("/api/auth/user/{id}")
    UserDto getUserById(@PathVariable("id") Long id);

    @GetMapping("/api/auth/user/username/{username}")
    UserDto getUserByUsername(@PathVariable("username") String username);

    @PostMapping("/api/auth/validate")
    Boolean validateToken(@RequestParam("token") String token);

    @GetMapping("/api/auth/user/token")
    String getUsernameFromToken(@RequestParam("token") String token);
}
