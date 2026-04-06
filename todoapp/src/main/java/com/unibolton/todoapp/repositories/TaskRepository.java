package com.unibolton.todoapp.repositories;

import com.unibolton.todoapp.models.Task;
import com.unibolton.todoapp.models.User;
import com.unibolton.todoapp.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // Φέρνει όλες τις εργασίες ενός χρήστη
    List<Task> findByUser(User user);
    
    // Φιλτράρισμα βάσει Κατηγορίας
    List<Task> findByUserAndCategory(User user, Category category);
    
    // Φιλτράρισμα βάσει Κατάστασης (Status)
    List<Task> findByUserAndStatus(User user, Task.Status status);
}