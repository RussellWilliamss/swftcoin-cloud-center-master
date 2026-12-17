package com.swftcoin.swap.starter;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication(scanBasePackages = {"com.swftcoin"})
@MapperScan(basePackages = {"com.swftcoin.db.dao"})
public class SwftcoinSwapStarterApplication {

    public static void main(String[] args) {
        SpringApplication.run(SwftcoinSwapStarterApplication.class, args);
    }

}
