package com.projects.todo_list.service;

import com.projects.todo_list.dto.TodoStats;
import com.projects.todo_list.exception.TodoNotFoundException;
import com.projects.todo_list.model.Todo;
import com.projects.todo_list.repository.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TodoServiceTest {

    @Mock
    private TodoRepository repository;

    @InjectMocks
    private TodoService service;

    private Todo todo;

    @BeforeEach
    void setUp() {
        todo = new Todo();
        todo.setId(1L);
        todo.setTitle("Buy groceries");
        todo.setDescription("Saturday market");
        todo.setCompleted(false);
    }

    @Test
    void findAll_ShouldReturnAllTodos() {
        List<Todo> expected = List.of(todo);
        when(repository.findAll()).thenReturn(expected);

        List<Todo> result = service.findAll();

        assertEquals(expected, result);
        verify(repository).findAll();
    }

    @Test
    void findById_WhenExists_ShouldReturnTodo() {
        when(repository.findById(1L)).thenReturn(Optional.of(todo));

        Todo result = service.findById(1L);

        assertEquals(todo, result);
        assertEquals("Buy groceries", result.getTitle());
        verify(repository).findById(1L);
    }

    @Test
    void findById_WhenNotExists_ShouldThrow() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(TodoNotFoundException.class, () -> service.findById(99L));
        verify(repository).findById(99L);
    }

    @Test
    void create_ShouldSaveAndReturnTodo() {
        Todo unsaved = new Todo();
        unsaved.setTitle("New item");

        when(repository.save(unsaved)).thenReturn(todo);

        Todo result = service.create(unsaved);

        assertEquals(todo, result);
        assertEquals(1L, result.getId());
        verify(repository).save(unsaved);
    }

    @Test
    void update_WhenExists_ShouldUpdateFields() {
        Todo updatedDetails = new Todo();
        updatedDetails.setTitle("Buy groceries updated");
        updatedDetails.setDescription("New description");
        updatedDetails.setCompleted(true);

        when(repository.findById(1L)).thenReturn(Optional.of(todo));
        when(repository.save(any(Todo.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Todo result = service.update(1L, updatedDetails);

        assertEquals("Buy groceries updated", result.getTitle());
        assertEquals("New description", result.getDescription());
        assertTrue(result.isCompleted());
        verify(repository).findById(1L);
        verify(repository).save(todo);
    }

    @Test
    void delete_ShouldDeleteById() {
        service.delete(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void getStats_ShouldReturnCorrectCounts() {
        when(repository.count()).thenReturn(5L);
        when(repository.countByCompleted(true)).thenReturn(3L);

        TodoStats stats = service.getStats();

        assertEquals(5L, stats.total());
        assertEquals(3L, stats.completed());
        assertEquals(2L, stats.pending());
        verify(repository).count();
        verify(repository).countByCompleted(true);
    }
}
