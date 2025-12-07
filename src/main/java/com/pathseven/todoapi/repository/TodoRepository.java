package com.pathseven.todoapi.repository;


import com.pathseven.todoapi.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo,Long> {

    List<Todo> findByCompleted(Boolean completed) ;
    List<Todo> findByTitleContainingIgnoreCase(String title);

    @Query("SELECT t FROM Todo t WHERE t.completed = false ORDER BY t.createdAt DESC")
    List<Todo> findIncompleteTodos();
}
