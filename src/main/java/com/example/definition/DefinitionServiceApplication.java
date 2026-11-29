package com.example.definition;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(proxyBeanMethods = false)
public class DefinitionServiceApplication {

    static void main(String[] args) {
        SpringApplication.run(DefinitionServiceApplication.class, args);
    }

}
