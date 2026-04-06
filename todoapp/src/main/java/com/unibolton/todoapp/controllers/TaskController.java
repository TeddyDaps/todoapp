package com.unibolton.todoapp.controllers;

import com.unibolton.todoapp.models.Task;
import com.unibolton.todoapp.models.User;
import com.unibolton.todoapp.repositories.UserRepository;
import com.unibolton.todoapp.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @Autowired
    private UserRepository userRepository;

    // READ: Φέρνει όλα τα tasks ενός χρήστη (π.χ. /api/tasks/user/1)
    @GetMapping("/user/{userId}")
    public List<Task> getTasks(@PathVariable Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Ο χρήστης δεν βρέθηκε"));
        return taskService.getAllTasksForUser(user);
    }

    // CREATE: Δημιουργία νέου task
    @PostMapping("/user/{userId}")
    public Task createTask(@PathVariable Long userId, @RequestBody Task task) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Ο χρήστης δεν βρέθηκε"));
        task.setUser(user);
        return taskService.saveTask(task);
    }

    // UPDATE: Ολοκλήρωση ενός task
    @PutMapping("/{taskId}/complete")
    public ResponseEntity<?> completeTask(@PathVariable Long taskId) {
        taskService.markAsCompleted(taskId);
        return ResponseEntity.ok("Το Task ολοκληρώθηκε επιτυχώς!");
    }

    // DELETE: Διαγραφή task
    @DeleteMapping("/{taskId}")
    public ResponseEntity<?> deleteTask(@PathVariable Long taskId) {
        taskService.deleteTask(taskId);
        return ResponseEntity.ok("Το Task διαγράφηκε!");
    }
}