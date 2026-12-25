package com.example;

import org.springframework.boot.SpringApplication;

public class TestSpringBootTestingDemoApplication {

    public static void main(String[] args) {
        SpringApplication.from(SpringBootTestingDemoApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
