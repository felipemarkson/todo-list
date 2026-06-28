package com.projects.todo_list.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateTodoRequest(@NotBlank String title, String description) {
}
