package com.ecommerce.ecommerce;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.bson.Document;
import org.junit.jupiter.api.Test;

public class RawMongoTest {

@Test
void testConnection() {
    
    ConnectionString cs =
            new ConnectionString(
                    "mongodb://admin:root@localhost:27017/ecommerce?authSource=admin");
    
    MongoClientSettings settings =
            MongoClientSettings.builder()
                    .applyConnectionString(cs)
                    .build();
    
    MongoClient client = MongoClients.create(settings);
    
    Document result =
            client.getDatabase("ecommerce")
                    .runCommand(new Document("ping", 1));
    
    System.out.println(result);
}
}
