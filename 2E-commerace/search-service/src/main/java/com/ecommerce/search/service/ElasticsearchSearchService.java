package com.ecommerce.search.service;

import com.ecommerce.search.dto.SearchRequest;
import com.ecommerce.search.entity.Product;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.sort.SortBuilders;
import org.elasticsearch.search.sort.SortOrder;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.NativeSearchQuery;
import org.springframework.data.elasticsearch.core.query.NativeSearchQueryBuilder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ElasticsearchSearchService {

    private final ElasticsearchOperations elasticsearchOperations;

    public List<Product> searchProducts(SearchRequest request) {
        log.info("Searching products with Elasticsearch query: {}", request.getQuery());
        
        BoolQueryBuilder boolQuery = QueryBuilders.boolQuery();
        
        // Text search in name and description
        if (request.getQuery() != null && !request.getQuery().trim().isEmpty()) {
            boolQuery.must(QueryBuilders.multiMatchQuery(request.getQuery())
                    .field("name", 2.0f)  // Boost name field
                    .field("description", 1.0f)
                    .type(org.elasticsearch.index.query.MultiMatchQueryBuilder.Type.BEST_FIELDS));
        }
        
        // Category filter
        if (request.getCategory() != null && !request.getCategory().trim().isEmpty()) {
            boolQuery.filter(QueryBuilders.termQuery("category", request.getCategory().toLowerCase()));
        }
        
        // Brand filter
        if (request.getBrand() != null && !request.getBrand().trim().isEmpty()) {
            boolQuery.filter(QueryBuilders.termQuery("brand", request.getBrand().toLowerCase()));
        }
        
        // Price range filter
        if (request.getMinPrice() != null || request.getMaxPrice() != null) {
            BoolQueryBuilder priceQuery = QueryBuilders.boolQuery();
            if (request.getMinPrice() != null) {
                priceQuery.must(QueryBuilders.rangeQuery("price").gte(request.getMinPrice()));
            }
            if (request.getMaxPrice() != null) {
                priceQuery.must(QueryBuilders.rangeQuery("price").lte(request.getMaxPrice()));
            }
            boolQuery.filter(priceQuery);
        }
        
        // Build the search query
        NativeSearchQueryBuilder queryBuilder = new NativeSearchQueryBuilder()
                .withQuery(boolQuery)
                .withMaxResults(100); // Limit results
        
        // Add sorting
        if ("price".equalsIgnoreCase(request.getSortBy())) {
            queryBuilder.withSort(SortBuilders.fieldSort("price")
                    .order("desc".equalsIgnoreCase(request.getSortOrder()) ? SortOrder.DESC : SortOrder.ASC));
        } else if ("name".equalsIgnoreCase(request.getSortBy())) {
            queryBuilder.withSort(SortBuilders.fieldSort("name.keyword")
                    .order("desc".equalsIgnoreCase(request.getSortOrder()) ? SortOrder.DESC : SortOrder.ASC));
        } else {
            // Default sorting by relevance
            queryBuilder.withSort(SortBuilders.scoreSort().order(SortOrder.DESC));
        }
        
        NativeSearchQuery searchQuery = queryBuilder.build();
        
        // Execute search
        SearchHits<Product> searchHits = elasticsearchOperations.search(searchQuery, Product.class);
        
        return searchHits.getSearchHits().stream()
                .map(SearchHit::getContent)
                .collect(Collectors.toList());
    }
    
    public List<Product> searchProductsByCategory(String category) {
        log.info("Searching products by category: {}", category);
        
        NativeSearchQuery searchQuery = new NativeSearchQueryBuilder()
                .withQuery(QueryBuilders.termQuery("category", category.toLowerCase()))
                .withMaxResults(100)
                .build();
        
        SearchHits<Product> searchHits = elasticsearchOperations.search(searchQuery, Product.class);
        return searchHits.getSearchHits().stream()
                .map(SearchHit::getContent)
                .collect(Collectors.toList());
    }
    
    public List<Product> searchProductsByBrand(String brand) {
        log.info("Searching products by brand: {}", brand);
        
        NativeSearchQuery searchQuery = new NativeSearchQueryBuilder()
                .withQuery(QueryBuilders.termQuery("brand", brand.toLowerCase()))
                .withMaxResults(100)
                .build();
        
        SearchHits<Product> searchHits = elasticsearchOperations.search(searchQuery, Product.class);
        return searchHits.getSearchHits().stream()
                .map(SearchHit::getContent)
                .collect(Collectors.toList());
    }
    
    public List<Product> searchProductsByText(String text) {
        log.info("Searching products by text: {}", text);
        
        NativeSearchQuery searchQuery = new NativeSearchQueryBuilder()
                .withQuery(QueryBuilders.multiMatchQuery(text)
                        .field("name", 2.0f)
                        .field("description", 1.0f))
                .withMaxResults(100)
                .build();
        
        SearchHits<Product> searchHits = elasticsearchOperations.search(searchQuery, Product.class);
        return searchHits.getSearchHits().stream()
                .map(SearchHit::getContent)
                .collect(Collectors.toList());
    }
    
    public Product getProductById(String productId) {
        log.info("Getting product by ID: {}", productId);
        
        NativeSearchQuery searchQuery = new NativeSearchQueryBuilder()
                .withQuery(QueryBuilders.termQuery("_id", productId))
                .build();
        
        SearchHits<Product> searchHits = elasticsearchOperations.search(searchQuery, Product.class);
        if (searchHits.hasSearchHits()) {
            return searchHits.getSearchHit(0).getContent();
        }
        return null;
    }
}
