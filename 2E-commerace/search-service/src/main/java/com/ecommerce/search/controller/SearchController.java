package com.ecommerce.search.controller;

import com.ecommerce.search.dto.SearchRequest;
import com.ecommerce.search.dto.SearchResponse;
import com.ecommerce.search.service.SearchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
@Slf4j
public class SearchController {

    private final SearchService searchService;

    @PostMapping("/products")
    public ResponseEntity<List<SearchResponse>> searchProducts(@Valid @RequestBody SearchRequest request) {
        log.info("Search request received: {}", request.getQuery());
        List<SearchResponse> results = searchService.searchProducts(request);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/products/category/{category}")
    public ResponseEntity<List<SearchResponse>> searchByCategory(@PathVariable String category) {
        log.info("Category search request received: {}", category);
        List<SearchResponse> results = searchService.searchProductsByCategory(category);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/products/brand/{brand}")
    public ResponseEntity<List<SearchResponse>> searchByBrand(@PathVariable String brand) {
        log.info("Brand search request received: {}", brand);
        List<SearchResponse> results = searchService.searchProductsByBrand(brand);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/products/{productId}")
    public ResponseEntity<SearchResponse> getProductById(@PathVariable String productId) {
        log.info("Product lookup request received: {}", productId);
        SearchResponse product = searchService.getProductById(productId);
        return ResponseEntity.ok(product);
    }
}
