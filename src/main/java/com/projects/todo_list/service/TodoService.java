package com.projects.todo_list.service;

import com.projects.todo_list.dto.TodoStats;
import com.projects.todo_list.exception.TodoNotFoundException;
import com.projects.todo_list.model.Todo;
import com.projects.todo_list.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {
    private final TodoRepository repository;

    @Transactional(readOnly = true)
    public List<Todo> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Todo findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    @Transactional
    public Todo create(Todo todo) {
        return repository.save(todo);
    }

    @Transactional
    public Todo update(Long id, Todo todoDetails) {
        Todo todo = findById(id);
        todo.setTitle(todoDetails.getTitle());
        todo.setDescription(todoDetails.getDescription());
        todo.setCompleted(todoDetails.isCompleted());
        return repository.save(todo);
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public TodoStats getStats() {
        long total = repository.count();
        long completed = repository.countByCompleted(true);
        return new TodoStats(total, completed, total - completed);
    }
}
