package com.ecommerce.ecommerce;


import com.ecommerce.ecommerce.entity.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import java.util.Date;
import java.util.List;

@SpringBootTest
public class MongoTemplateTest {

    @Autowired
    private MongoTemplate mongoTemplateTest;
    
    @Test
   public void mongoTemplateTest(){
        
        Query query;
        query = new Query(Criteria.where("status")
                                        .in("COMPLETED","READY")
                                        .and("totalPrice")
                                        .gt(120));
        
        query.fields().include(new String[]{"id","status"});
        query.limit(5);
        List<Order> orderList=mongoTemplateTest.find(query,Order.class);
        orderList.forEach(order->System.out.println(order));
   }

@Test
public void mongoTemplateUpdateTest(){
    
    Query query;
    query = new Query(Criteria.where("status").is("COMPLETED"));
    
    Update update = new Update().set("status","SHIPPED").set("updatedAt",new Date());
    
    mongoTemplateTest.updateMulti(query,update,Order.class);
}
}
