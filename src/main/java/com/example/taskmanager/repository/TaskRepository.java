package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    // You don't need to add any code here yet
    // You get save(), findAll(), findById(), deleteById() for free
}
