package com.zhiguang.ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AiSummaryApplication {
    public static void main(String[] args) {
        SpringApplication.run(AiSummaryApplication.class, args);
    }
}
