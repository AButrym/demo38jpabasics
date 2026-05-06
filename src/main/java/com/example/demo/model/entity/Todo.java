package com.example.demo.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.LinkedHashSet;
import java.util.Set;

import static jakarta.persistence.GenerationType.IDENTITY;

// Programme -> Spring Data JPA -> JPA -> Hibernate -> JDBC -> DB Driver -> DB

@Getter @Setter
//@ToString() // generate toString() with Lombok, Don't do it!
@NoArgsConstructor @AllArgsConstructor
@Entity(name = "Todo") // JPQL = HQL
@Table(name = "todos") // native SQL
public class Todo {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;
    @Column(name = "title")
    private String title;
    private String description;
    private boolean done;

    @OneToMany(mappedBy = "todo", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Task> tasks = new LinkedHashSet<>();

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
               "id = " + id + ", " +
               "title = " + title + ", " +
               "description = " + description + ", " +
               "done = " + done +
               "tasks = " + tasks +
               ")";
    }
}
