package com.example.demo;

import com.example.demo.model.entity.Task;
import com.example.demo.model.entity.Todo;
import com.example.demo.repo.TodoRepository;
import com.example.demo.services.TodoService;
import jakarta.persistence.EntityManager;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Demo38Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo38Application.class, args);
    }

    @Bean
    CommandLineRunner runner(
            TodoService todoService
    ) {
        return args -> {
            todoService.foo();
        };
    }

}
