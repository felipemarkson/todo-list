package com.projects.todo_list.dto;

import com.projects.todo_list.model.Todo;

public record TodoView(Long id, String title, String description, boolean completed, String renderedDescription) {
    public static TodoView from(Todo todo, String renderedDescription) {
        return new TodoView(todo.getId(), todo.getTitle(), todo.getDescription(), todo.isCompleted(), renderedDescription);
    }
}
