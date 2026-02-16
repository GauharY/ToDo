package com.example.todo.service;

import com.example.todo.models.TaskModel;
import com.example.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    // Create
    public TaskModel addTask(TaskModel task) {
        return repository.save(task);
    }

    // Read
    public List<TaskModel> getTasks() {
        return repository.findAll();
    }

    // Read by id
    public TaskModel getTaskById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    // Update
    public TaskModel updateTask(String id, TaskModel updatedTask) {
        TaskModel existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        existing.setName(updatedTask.getName());
        existing.setNumber(updatedTask.getNumber());
        existing.setDescription(updatedTask.getDescription());

        return repository.save(existing);
    }

    // Delete
    public void deleteTask(String id) {
        repository.deleteById(id);
    }
}
