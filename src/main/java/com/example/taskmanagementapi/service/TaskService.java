package com.example.taskmanagementapi.service;

import com.example.taskmanagementapi.dto.request.CreateTaskRequest;
import com.example.taskmanagementapi.dto.request.UpdateTaskRequest;
import com.example.taskmanagementapi.entity.Task;
import com.example.taskmanagementapi.enums.TaskStatus;
import com.example.taskmanagementapi.errors.ResourceNotFoundException;
import com.example.taskmanagementapi.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.List;

/**
 * @author : Nikolai Degtiarev
 * created : 06.03.26
 *
 *
 **/
@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;

    public Page<Task> findAll(Pageable pageable) {
        return taskRepository.findAll(pageable);
    }

    public Task findById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Задача с ID " + id + " не найдена"));
    }

    public Task create(CreateTaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDueDate(request.getDueDate());
        return taskRepository.save(task);
    }

    public Task update(Long id, UpdateTaskRequest request) {
        Task task = findById(id);
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setDueDate(request.getDueDate());
        return taskRepository.save(task);
    }

    public Task updateStatus(Long id, TaskStatus status) {
        Task task = findById(id);
        task.setStatus(status);
        return taskRepository.save(task);
    }

    public void delete(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Задача с ID " + id + " не найдена");
        }
        taskRepository.deleteById(id);
    }

    public List<Task> findByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    public List<Task> search(String keyword) {
        return taskRepository.findByTitleContainingIgnoreCase(keyword);
    }
}
