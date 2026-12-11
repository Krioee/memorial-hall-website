package com.example;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.mapper")
public class Pro012Application {

    public static void main(String[] args) {
        SpringApplication.run(Pro012Application.class, args);
    }

}
