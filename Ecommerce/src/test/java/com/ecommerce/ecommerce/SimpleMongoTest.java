package com.ecommerce.ecommerce;

import com.ecommerce.ecommerce.entity.Address;
import com.ecommerce.ecommerce.entity.Product;
import com.ecommerce.ecommerce.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import com.ecommerce.ecommerce.entity.Order;
import com.ecommerce.ecommerce.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;

import java.util.List;

@SpringBootTest
public class SimpleMongoTest {

@Autowired
private OrderRepository orderRepository;

@Autowired
private ProductRepository productRepository;
//
//@Autowired
//private MongoTemplate mongoTemplate;
//
//@Autowired
//private Environment environment;
//
//@Test
//void debugMongoProperties() {
//    System.out.println("spring.data.mongodb.uri = "
//                               + environment.getProperty("spring.data.mongodb.uri"));
//
//    System.out.println("spring.mongodb.uri = "
//                               + environment.getProperty("spring.mongodb.uri"));
//}
//
@Test
void testCreateOrder() {

//    for (int i = 1; i <= 10; i++) {
    Product laptop=Product.builder()
                          .name("Gaming Laptop")
                          .category("Electronics")
                          .price(2800)
                          .build();
    productRepository.save(laptop);
    
    Product phone=Product.builder()
                           .name("Iphone 12")
                           .category("Electronics")
                           .price(1699)
                           .build();
    
    productRepository.save(phone);
    
        Order order = Order.builder()
                              .quantity(22)
                              .totalPrice(240.0)
                              .status("COMPLETED")
                              .products(List.of(laptop,phone))
                              .address(Address.builder()
                                               .line1("Line 1 Address")
                                               .city("Delhi")
                                               .state("Delhi")
                                               .country("India")
                                               .build())
                              .build();
        
        Order newOrder=orderRepository.insert(order);
    System.out.println(newOrder.getStatus());
    
    
//    }
}
//
//@Test
//void printMongoUri() {
//    System.out.println(
//            environment.getProperty("spring.data.mongodb.uri")
//    );
//}

@Autowired
private Environment env;

@Test
void printMongoProperties() {
    
    System.out.println("URI = " +
                               env.getProperty("spring.data.mongodb.uri"));
    
    System.out.println("HOST = " +
                               env.getProperty("spring.data.mongodb.host"));
    
    System.out.println("PORT = " +
                               env.getProperty("spring.data.mongodb.port"));
    
    System.out.println("DATABASE = " +
                               env.getProperty("spring.data.mongodb.database"));
    
    System.out.println("USERNAME = " +
                               env.getProperty("spring.data.mongodb.username"));
    
    System.out.println("PASSWORD = " +
                               env.getProperty("spring.data.mongodb.password"));
}

@Test
public void testGetOrder(){
//    List<Order> orders = orderRepository.findByStatusAndQuantityGreaterThan("PENDING", 4);
    
    Pageable pageRequest= PageRequest.of(0, 5, Sort.by(Sort.Direction.ASC,"totalPrice"));
    List<Order> orders = orderRepository.findAll(pageRequest).toList();
    for (Order order : orders) {
        System.out.println(order);
    }
}

@Test
public void testGetOrderByDesc(){
    List<Order> orders = orderRepository.findByStatusAndQuantityGreaterThanOrderByCreatedAtDesc("COMPLETED", 4);
    for (Order order : orders) {
        System.out.println(order);
    }
}

@Test
public void testdeleteAll(){
    List<Order> orders = orderRepository.findByStatusAndQuantityGreaterThan("PENDING", 4);
    orderRepository.deleteAll(orders);
}

@Test
public void testGetOrderByCity(){
//    List<Order> orders = orderRepository.findByAddressCity("Delhi");
//    orders.forEach(order -> System.out.println(order));
    List<Order> orders = orderRepository.findByCity("Delhi");
    orders.forEach(order -> System.out.println(order));
}


}