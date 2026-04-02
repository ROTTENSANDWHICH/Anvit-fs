package com.anvit.todo.controller;

import com.anvit.todo.dto.TodoUpdateRequest;
import com.anvit.todo.entity.Todo;
import com.anvit.todo.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping("/createTable")
    public ResponseEntity<Map<String, String>> createTable() {
        todoService.createTable();
        return ResponseEntity.ok(Map.of("message", "Table todo created or already exists"));
    }

    @GetMapping("/getALLtopics")
    public ResponseEntity<List<Todo>> getAllTopics() {
        return ResponseEntity.ok(todoService.getAllTopics());
    }

    @GetMapping("/getTask/{id}")
    public ResponseEntity<Todo> getTask(@PathVariable Integer id) {
        return todoService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Todo> updateTask(
            @PathVariable Integer id,
            @RequestBody TodoUpdateRequest body) {
        return todoService.updateTask(id, body.getTitle(), body.getStatus())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Integer id) {
        if (todoService.deleteTask(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
