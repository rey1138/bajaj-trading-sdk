package com.bajaj.trading;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class TradingSdkApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(TradingSdkApplication.class, args);
    }
}
