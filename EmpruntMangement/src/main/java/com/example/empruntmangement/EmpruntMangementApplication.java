package com.example.empruntmangement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class EmpruntMangementApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmpruntMangementApplication.class, args);
    }

}
