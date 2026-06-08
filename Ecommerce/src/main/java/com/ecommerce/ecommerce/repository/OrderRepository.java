package com.ecommerce.ecommerce.repository;

import com.ecommerce.ecommerce.entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends MongoRepository<Order,String> {
    List<Order> findByStatusAndQuantityGreaterThan(String status, Integer quantity);
    List<Order> findByStatusAndQuantityGreaterThanOrderByCreatedAtDesc(String status, Integer quantity);
    List<Order> findByAddressCity(String city);
    
    @Query(value = "{'address.city':?0}",fields = "{'_id':1,'quantity':1}")
    List<Order> findByCity(String city);
}
