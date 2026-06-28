package com.projects.todo_list.controller;

import com.projects.todo_list.dto.TodoView;
import com.projects.todo_list.model.Todo;
import com.projects.todo_list.service.MarkdownRenderer;
import com.projects.todo_list.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/html")
@RequiredArgsConstructor
public class TodoHTMLController {
    private final TodoService service;
    private final MarkdownRenderer markdownRenderer;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("todos", toViews(service.findAll()));
        model.addAttribute("stats", service.getStats());
        return "index";
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("todos", toViews(service.findAll()));
        model.addAttribute("stats", service.getStats());
        return "fragments/todo-list :: listWithStats";
    }

    @PostMapping("/create")
    public String create(@RequestParam String title,
                         @RequestParam(required = false) String description,
                         Model model) {
        Todo todo = new Todo();
        todo.setTitle(title);
        todo.setDescription(description);
        service.create(todo);

        model.addAttribute("todos", toViews(service.findAll()));
        model.addAttribute("stats", service.getStats());
        return "fragments/todo-list :: listWithStats";
    }

    @PostMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id, Model model) {
        Todo todo = service.findById(id);
        todo.setCompleted(!todo.isCompleted());
        service.update(id, todo);

        model.addAttribute("todos", toViews(service.findAll()));
        model.addAttribute("stats", service.getStats());
        return "fragments/todo-list :: listWithStats";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, Model model) {
        service.delete(id);

        model.addAttribute("todos", toViews(service.findAll()));
        model.addAttribute("stats", service.getStats());
        return "fragments/todo-list :: listWithStats";
    }

    @PostMapping("/preview")
    public String previewDescription(@RequestParam String description, Model model) {
        model.addAttribute("draft", description);
        model.addAttribute("rendered", markdownRenderer.render(description));
        return "fragments/todo-list :: descriptionPreview";
    }

    private List<TodoView> toViews(List<Todo> todos) {
        return todos.stream()
                .map(t -> TodoView.from(t, markdownRenderer.render(t.getDescription())))
                .toList();
    }
}
