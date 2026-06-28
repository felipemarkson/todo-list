package com.projects.todo_list.repository;

import com.projects.todo_list.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    long countByCompleted(boolean completed);
}