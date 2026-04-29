package com.example.demo.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

import static jakarta.persistence.GenerationType.IDENTITY;

// Programme -> Spring Data JPA -> JPA -> Hibernate -> JDBC -> DB Driver -> DB

@Getter @Setter
@ToString // generate toString() with Lombok, Don't do it!
@NoArgsConstructor @AllArgsConstructor
@Entity
public class Todo {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;
    private String title;
    private String description;
    private boolean done;
}
