package com.example.taskmanagementapi.dto.response;

import com.example.taskmanagementapi.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author : Nikolai Degtiarev
 * created : 06.03.26
 *
 *
 **/
@Data
@AllArgsConstructor
public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private LocalDate dueDate;
    private LocalDateTime createdAt;
}
