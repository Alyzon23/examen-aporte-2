package com.techsolutions.alyzon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AlyzonApplication {
    public static void main(String[] args) {
        SpringApplication.run(AlyzonApplication.class, args);
    }
}
