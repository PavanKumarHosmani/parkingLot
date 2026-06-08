package com.ecommerce.ecommerce.entity;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Document(collection="orders")
@CompoundIndex(name="idx_quantity_status",def = "{'quantity':-1,'status':1}")
@CompoundIndex(name="idx_address_city",def = "{'address.city':-1}")
public class Order {
    @Id
    private String id;
    private Integer quantity;
    private Double totalPrice;
    
    @Indexed
    private String status;
    
    @CreatedDate
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    private LocalDateTime updatedAt;
    
    private Address address;
    
    private List<Product> products;
    
}
