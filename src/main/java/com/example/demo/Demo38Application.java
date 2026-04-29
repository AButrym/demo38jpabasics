package com.example.demo;

import com.example.demo.model.entity.Todo;
import com.example.demo.repo.TodoRepository;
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
    CommandLineRunner runner(TodoRepository repo) {
        return args -> {
            repo.deleteAll();
            var todo1 = new Todo();
            todo1.setTitle("Start learning JPA");
            todo1.setDescription("Learn JPA with Spring");
            System.out.println(todo1);
            todo1 = repo.saveAndFlush(todo1);
            System.out.println(todo1);

            var todo2 = new Todo();
            todo2.setTitle("Finish learning JPA");
            todo2.setDescription("Learn JPA with Spring Data JPA");
            repo.saveAndFlush(todo2);

            System.out.println(repo.findAll());
        };
    }

}
