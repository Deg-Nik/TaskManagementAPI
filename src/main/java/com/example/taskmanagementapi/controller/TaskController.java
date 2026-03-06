package com.example.taskmanagementapi.controller;

import com.example.taskmanagementapi.dto.request.CreateTaskRequest;
import com.example.taskmanagementapi.dto.request.UpdateStatusRequest;
import com.example.taskmanagementapi.dto.request.UpdateTaskRequest;
import com.example.taskmanagementapi.dto.response.TaskResponse;
import com.example.taskmanagementapi.entity.Task;
import com.example.taskmanagementapi.enums.TaskStatus;
import com.example.taskmanagementapi.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
@Tag(name = "Tasks", description = "API управления задачами")
public class TaskController {

    private final TaskService taskService;

    @Operation(summary = "Получить все задачи с пагинацией")
    @GetMapping
    public ResponseEntity<Page<TaskResponse>> getAllTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<TaskResponse> tasks = taskService.findAll(pageable)
                .map(this::toResponse);

        return ResponseEntity.ok(tasks);
    }

    @Operation(summary = "Получить задачу по ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Задача найдена"),
            @ApiResponse(responseCode = "404", description = "Задача не найдена")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTask(@PathVariable Long id) {
        Task task = taskService.findById(id);
        return ResponseEntity.ok(toResponse(task));
    }

    @Operation(summary = "Создать новую задачу")
    @ApiResponse(responseCode = "201", description = "Задача создана")
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody CreateTaskRequest request) {

        Task task = taskService.create(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(toResponse(task));
    }

    @Operation(summary = "Обновить задачу полностью")
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTaskRequest request) {

        Task task = taskService.update(id, request);
        return ResponseEntity.ok(toResponse(task));
    }

    @Operation(summary = "Изменить статус задачи")
    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateStatusRequest request) {

        Task task = taskService.updateStatus(id, request.getStatus());
        return ResponseEntity.ok(toResponse(task));
    }

    @Operation(summary = "Удалить задачу")
    @ApiResponse(responseCode = "204", description = "Задача удалена")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Фильтр по статусу")
    @GetMapping("/filter")
    public ResponseEntity<List<TaskResponse>> filterByStatus(
            @RequestParam TaskStatus status) {

        List<TaskResponse> tasks = taskService.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(tasks);
    }

    @Operation(summary = "Поиск по ключевому слову")
    @GetMapping("/search")
    public ResponseEntity<List<TaskResponse>> search(
            @RequestParam String q) {

        List<TaskResponse> tasks = taskService.search(q)
                .stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(tasks);
    }

    private TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getDueDate(),
                task.getCreatedAt()
        );
    }
}
