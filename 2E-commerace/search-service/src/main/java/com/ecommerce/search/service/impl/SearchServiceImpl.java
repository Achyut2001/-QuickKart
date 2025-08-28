package com.ecommerce.search.service.impl;

import com.ecommerce.search.dto.SearchRequest;
import com.ecommerce.search.dto.SearchResponse;
import com.ecommerce.search.entity.Product;
import com.ecommerce.search.feign.LocationAvailabilityFeignClient;
import com.ecommerce.search.service.ElasticsearchSearchService;
import com.ecommerce.search.service.KafkaProducerService;
import com.ecommerce.search.service.SearchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SearchServiceImpl implements SearchService {

    private final ElasticsearchSearchService elasticsearchSearchService;
    private final LocationAvailabilityFeignClient locationAvailabilityFeignClient;
    private final KafkaProducerService kafkaProducerService;

    @Override
    public List<SearchResponse> searchProducts(SearchRequest request) {
        log.info("Searching products with Elasticsearch query: {}", request.getQuery());
        
        List<Product> products = elasticsearchSearchService.searchProducts(request);
        
        List<SearchResponse> responses = products.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
        
        // Publish search event to Kafka for recommendation service
        String event = String.format("{\"query\":\"%s\",\"category\":\"%s\",\"brand\":\"%s\",\"resultsCount\":%d}",
                request.getQuery(),
                request.getCategory() != null ? request.getCategory() : "",
                request.getBrand() != null ? request.getBrand() : "",
                responses.size());
        kafkaProducerService.publishSearchEvent(event);
        
        return responses;
    }

    @Override
    public List<SearchResponse> searchProductsByCategory(String category) {
        log.info("Searching products by category: {}", category);
        List<Product> products = elasticsearchSearchService.searchProductsByCategory(category);
        return products.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<SearchResponse> searchProductsByBrand(String brand) {
        log.info("Searching products by brand: {}", brand);
        List<Product> products = elasticsearchSearchService.searchProductsByBrand(brand);
        return products.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SearchResponse getProductById(String productId) {
        log.info("Getting product by ID: {}", productId);
        Product product = elasticsearchSearchService.getProductById(productId);
        if (product == null) {
            throw new RuntimeException("Product not found with id: " + productId);
        }
        return convertToResponse(product);
    }

    private SearchResponse convertToResponse(Product product) {
        SearchResponse response = new SearchResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setCategory(product.getCategory());
        response.setBrand(product.getBrand());
        response.setImageUrl(product.getImageUrl());
        response.setStockQuantity(product.getStockQuantity());
        response.setCreatedAt(product.getCreatedAt());
        
        // Check availability via Location Availability Service if pincode is provided
        // This would need to be implemented based on the actual API
        response.setIsAvailable(product.getStockQuantity() > 0);
        
        return response;
    }
}
