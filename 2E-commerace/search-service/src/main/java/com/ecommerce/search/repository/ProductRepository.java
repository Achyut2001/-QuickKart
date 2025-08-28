package com.ecommerce.search.repository;

import com.ecommerce.search.entity.Product;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends ElasticsearchRepository<Product, String> {

    List<Product> findByCategoryIgnoreCase(String category);
    
    List<Product> findByBrandIgnoreCase(String brand);
    
    List<Product> findByNameContainingIgnoreCase(String name);
    
    List<Product> findByDescriptionContainingIgnoreCase(String description);
}
