package com.cloudvine.devpilot.business;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author: HB
 * @dateTime: 2026/5/15 15:40
 * @description: 启动类
 */
@SpringBootApplication
public class BusinessApplication {
    public static void main(String[] args) {
        SpringApplication.run(BusinessApplication.class, args);
        System.out.println("DevPilot Application Start Successfully");
    }
}