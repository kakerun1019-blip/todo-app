package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.mybatis.spring.annotation.MapperScan;   

@SpringBootApplication
@ComponentScan(basePackages = {"org.example", "sample"})
@MapperScan("sample.common.dao.mapper")   
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}