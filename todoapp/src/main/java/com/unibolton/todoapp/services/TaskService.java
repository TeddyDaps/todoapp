package com.unibolton.todoapp.services;

import com.unibolton.todoapp.models.Task;
import com.unibolton.todoapp.models.User;
import com.unibolton.todoapp.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    // Το @Autowired λέει στο Spring: "Φέρε μου το Repository αυτόματα" (Dependency Injection)
    @Autowired
    private TaskRepository taskRepository;

    // READ (Διάβασμα): Φέρνει όλες τις εργασίες του φοιτητή
    public List<Task> getAllTasksForUser(User user) {
        return taskRepository.findByUser(user);
    }

    // CREATE / UPDATE (Δημιουργία / Ανανέωση): Αποθηκεύει ένα Task
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    // UPDATE (Ολοκλήρωση): Αλλάζει το Status σε COMPLETED
    public void markAsCompleted(Long taskId) {
        Task task = taskRepository.findById(taskId)
            .orElseThrow(() -> new RuntimeException("Το Task δεν βρέθηκε!"));
        
        task.setStatus(Task.Status.COMPLETED);
        taskRepository.save(task);
    }

    // DELETE (Διαγραφή)
    public void deleteTask(Long taskId) {
        taskRepository.deleteById(taskId);
    }
}