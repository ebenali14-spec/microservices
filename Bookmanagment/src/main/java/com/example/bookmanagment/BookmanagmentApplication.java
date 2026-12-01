package com.example.bookmanagment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;


@SpringBootApplication
@EnableDiscoveryClient
public class BookmanagmentApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookmanagmentApplication.class, args);
    }

}
