package com.gustavo.todo.controller;

import com.gustavo.todo.model.Task;
import com.gustavo.todo.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public List<Task> getTasks() {
        return service.getAllTasks();
    }

@PostMapping
public Task createTask(@RequestBody Task task) {
    return service.createTask(task);
}


    @PutMapping("/{id}")
    public void toggleTask(@PathVariable Long id) {
        service.toggleCompleted(id);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        service.deleteTask(id);
    }
}
