package com.task.controller;

import com.task.model.Task;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * REST Controller for Task Management
 * Handles all task-related API endpoints
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    // In-memory storage for tasks
    private List<Task> tasks = new ArrayList<>();
    private Long nextId = 1L;

    // Constructor - Initialize with sample data
    public TaskController() {
        tasks.add(new Task(nextId++, "Complete Spring Boot Assignment", 
                "Finish all 5 questions and bonus", false, "HIGH", "2026-02-15"));
        tasks.add(new Task(nextId++, "Study for Database Exam", 
                "Review normalization and SQL joins", false, "HIGH", "2026-02-20"));
        tasks.add(new Task(nextId++, "Buy Groceries", 
                "Milk, bread, eggs, vegetables", false, "MEDIUM", "2026-02-10"));
        tasks.add(new Task(nextId++, "Gym Workout", 
                "Cardio and strength training", true, "MEDIUM", "2026-02-09"));
        tasks.add(new Task(nextId++, "Read Book Chapter", 
                "Chapter 5 of Clean Code", false, "LOW", "2026-02-25"));
        tasks.add(new Task(nextId++, "Team Meeting Notes", 
                "Prepare agenda for weekly sync", true, "LOW", "2026-02-08"));
    }

    /**
     * GET /api/tasks - Get all tasks
     * @return List of all tasks
     */
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(tasks);
    }

    /**
     * GET /api/tasks/{taskId} - Get task by ID
     * @param taskId Task ID
     * @return Task object or 404 if not found
     */
    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long taskId) {
        Optional<Task> task = tasks.stream()
                .filter(t -> t.getTaskId().equals(taskId))
                .findFirst();
        
        return task.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/tasks/status?completed={true/false} - Get tasks by completion status
     * @param completed Completion status (true/false)
     * @return List of tasks matching the status
     */
    @GetMapping("/status")
    public ResponseEntity<List<Task>> getTasksByStatus(@RequestParam boolean completed) {
        List<Task> filteredTasks = tasks.stream()
                .filter(t -> t.isCompleted() == completed)
                .toList();
        
        return ResponseEntity.ok(filteredTasks);
    }

    /**
     * GET /api/tasks/priority/{priority} - Get tasks by priority
     * @param priority Priority level (LOW, MEDIUM, HIGH)
     * @return List of tasks with the specified priority
     */
    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<Task>> getTasksByPriority(@PathVariable String priority) {
        List<Task> filteredTasks = tasks.stream()
                .filter(t -> t.getPriority().equalsIgnoreCase(priority))
                .toList();
        
        return ResponseEntity.ok(filteredTasks);
    }

    /**
     * POST /api/tasks - Create new task
     * @param task Task object from request body
     * @return Created task with 201 status
     */
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        task.setTaskId(nextId++);
        tasks.add(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    /**
     * PUT /api/tasks/{taskId} - Update task
     * @param taskId Task ID to update
     * @param updatedTask Updated task information
     * @return Updated task or 404 if not found
     */
    @PutMapping("/{taskId}")
    public ResponseEntity<Task> updateTask(@PathVariable Long taskId,
                                           @RequestBody Task updatedTask) {
        Optional<Task> existingTask = tasks.stream()
                .filter(t -> t.getTaskId().equals(taskId))
                .findFirst();
        
        if (existingTask.isPresent()) {
            Task task = existingTask.get();
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setCompleted(updatedTask.isCompleted());
            task.setPriority(updatedTask.getPriority());
            task.setDueDate(updatedTask.getDueDate());
            return ResponseEntity.ok(task);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * PATCH /api/tasks/{taskId}/complete - Mark task as completed
     * @param taskId Task ID
     * @return Updated task or 404 if not found
     */
    @PatchMapping("/{taskId}/complete")
    public ResponseEntity<Task> markTaskAsCompleted(@PathVariable Long taskId) {
        Optional<Task> existingTask = tasks.stream()
                .filter(t -> t.getTaskId().equals(taskId))
                .findFirst();
        
        if (existingTask.isPresent()) {
            Task task = existingTask.get();
            task.setCompleted(true);
            return ResponseEntity.ok(task);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /api/tasks/{taskId} - Delete task
     * @param taskId Task ID to delete
     * @return 204 No Content if successful, 404 if not found
     */
    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) {
        boolean removed = tasks.removeIf(t -> t.getTaskId().equals(taskId));
        
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}