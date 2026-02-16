package com.example.todo.controller;

import com.example.todo.models.TaskModel;
import com.example.todo.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@CrossOrigin
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    // Create
    @PostMapping
    public TaskModel addTask(@RequestBody TaskModel task) {
        return service.addTask(task);
    }

    // Read
    @GetMapping
    public List<TaskModel> getTasks() {
        return service.getTasks();
    }

    // Read by id
    @GetMapping("/{id}")
    public TaskModel getTaskById(@PathVariable String id) {
        return service.getTaskById(id);
    }

    // Update
    @PutMapping("/{id}")
    public TaskModel updateTask(@PathVariable String id,
                                @RequestBody TaskModel task) {
        return service.updateTask(id, task);
    }

    // Delete
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable String id) {
        service.deleteTask(id);
    }
}
