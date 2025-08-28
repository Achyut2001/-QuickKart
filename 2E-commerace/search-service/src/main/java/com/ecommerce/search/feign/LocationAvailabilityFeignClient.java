package com.ecommerce.search.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "location-availability-service")
public interface LocationAvailabilityFeignClient {

    @GetMapping("/api/location/check/{productId}")
    Boolean checkProductAvailability(@PathVariable("productId") Long productId, @RequestParam("pincode") String pincode);

    @GetMapping("/api/location/products/{pincode}")
    Object getAvailableProductsInLocation(@PathVariable("pincode") String pincode);
}
