package com.example.demo.services;

import com.example.demo.model.entity.Task;
import com.example.demo.model.entity.Todo;
import com.example.demo.repo.TodoRepository;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class TodoService {
    private TodoRepository repo;
    private EntityManager em;

    @Transactional
    public void foo() {
        repo.deleteAll();
        var todo1 = new Todo();
        todo1.setTitle("Start learning JPA");
        todo1.setDescription("Learn JPA with Spring");
        System.out.println(todo1);
        todo1 = repo.saveAndFlush(todo1);
        System.out.println(todo1);

        Task task1 = Task.builder()
                .name("Learn JPA")
                .todo(todo1)
                .build();
        todo1.getTasks().add(task1);

        var todo2 = new Todo();
        todo2.setTitle("Finish learning JPA");
        todo2.setDescription("Learn JPA with Spring Data JPA");
        repo.saveAndFlush(todo2);

        em.flush();
        em.clear();

        Task task2 = Task.builder()
                .name("Learn Hibernate")
                .build();
        var todo21 = repo.getReferenceById(2L);
        task2.setTodo(todo21);

        em.persist(task2);

        em.flush();
        em.clear();

        System.out.println(repo.findAll());
    }
}
