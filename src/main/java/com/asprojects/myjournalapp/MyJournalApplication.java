package com.asprojects.myjournalapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class MyJournalApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyJournalApplication.class, args);
        System.out.println("runnning.....");
    }
    @Bean
    public PlatformTransactionManager transactionManager(MongoDatabaseFactory dbFactory) {
        return new MongoTransactionManager(dbFactory);
    }
    @Bean
    CommandLineRunner runner(MongoTemplate mongoTemplate) {
        return args -> {
            System.out.println("Connected to the database successfully");
            // Perform further operations with mongoTemplate here if needed
        };
    }

}
