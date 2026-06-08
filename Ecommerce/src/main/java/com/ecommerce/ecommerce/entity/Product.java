package com.ecommerce.ecommerce.entity;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "products")
@Builder
public class Product {
    private String id;
    private String name;
    
    @Indexed
    private String category;
    
    @Indexed
    private double price;
    
    @DBRef(lazy = true)
    private List<Product> products;
}
