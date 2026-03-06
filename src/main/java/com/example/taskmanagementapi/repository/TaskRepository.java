package com.example.taskmanagementapi.repository;

import com.example.taskmanagementapi.entity.Task;
import com.example.taskmanagementapi.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author : Nikolai Degtiarev
 * created : 06.03.26
 *
 *
 **/
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(TaskStatus status);
    List<Task> findByTitleContainingIgnoreCase(String keyword);
}
