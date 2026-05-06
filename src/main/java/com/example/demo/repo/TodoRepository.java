package com.example.demo.repo;

import com.example.demo.model.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Set;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByDoneFalse();

    @Query("select t from Todo t where t.done = true and t.title like :title order by t.id DESC")
    Set<Todo> findCompleted(@Param("title") String title);

}