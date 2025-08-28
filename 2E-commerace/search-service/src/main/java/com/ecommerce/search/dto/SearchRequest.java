package com.ecommerce.search.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchRequest {

    @NotBlank(message = "Search query is required")
    private String query;
    
    private String category;
    private String brand;
    private String pincode;
    private Double minPrice;
    private Double maxPrice;
    private String sortBy = "name"; // name, price, rating
    private String sortOrder = "asc"; // asc, desc
}
