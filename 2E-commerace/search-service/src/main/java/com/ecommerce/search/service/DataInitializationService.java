package com.ecommerce.search.service;

import com.ecommerce.search.entity.Product;
import com.ecommerce.search.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DataInitializationService implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        log.info("Initializing Elasticsearch with sample product data...");
        
        // Clear existing data
        productRepository.deleteAll();
        
        // Create sample products
        List<Product> sampleProducts = Arrays.asList(
            createProduct("1", "iPhone 15 Pro", "Latest iPhone with advanced camera system and A17 Pro chip", 
                         new BigDecimal("999.99"), "Electronics", "Apple", "iphone15.jpg", 50),
            createProduct("2", "Samsung Galaxy S24", "Premium Android smartphone with AI features", 
                         new BigDecimal("899.99"), "Electronics", "Samsung", "galaxy-s24.jpg", 45),
            createProduct("3", "MacBook Pro 16", "Professional laptop for developers and creatives", 
                         new BigDecimal("2499.99"), "Electronics", "Apple", "macbook-pro.jpg", 30),
            createProduct("4", "Nike Air Max 270", "Comfortable running shoes with Air Max technology", 
                         new BigDecimal("129.99"), "Footwear", "Nike", "nike-airmax.jpg", 100),
            createProduct("5", "Adidas Ultraboost 22", "Premium running shoes with Boost midsole", 
                         new BigDecimal("179.99"), "Footwear", "Adidas", "adidas-ultraboost.jpg", 75),
            createProduct("6", "Sony WH-1000XM5", "Wireless noise-canceling headphones", 
                         new BigDecimal("399.99"), "Electronics", "Sony", "sony-headphones.jpg", 60),
            createProduct("7", "Canon EOS R6", "Full-frame mirrorless camera for professionals", 
                         new BigDecimal("2499.99"), "Electronics", "Canon", "canon-eos-r6.jpg", 25),
            createProduct("8", "Levi's 501 Original Jeans", "Classic straight-fit denim jeans", 
                         new BigDecimal("79.99"), "Clothing", "Levi's", "levis-501.jpg", 200),
            createProduct("9", "Uniqlo Ultra Light Down Jacket", "Lightweight and warm down jacket", 
                         new BigDecimal("89.99"), "Clothing", "Uniqlo", "uniqlo-jacket.jpg", 150),
            createProduct("10", "Dell XPS 13", "Premium ultrabook with InfinityEdge display", 
                         new BigDecimal("1199.99"), "Electronics", "Dell", "dell-xps13.jpg", 40)
        );
        
        // Save all products
        productRepository.saveAll(sampleProducts);
        
        log.info("Successfully initialized Elasticsearch with {} sample products", sampleProducts.size());
    }
    
    private Product createProduct(String id, String name, String description, BigDecimal price, 
                                String category, String brand, String imageUrl, Integer stockQuantity) {
        Product product = new Product();
        product.setId(id);
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setCategory(category.toLowerCase());
        product.setBrand(brand.toLowerCase());
        product.setImageUrl(imageUrl);
        product.setStockQuantity(stockQuantity);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        return product;
    }
}
