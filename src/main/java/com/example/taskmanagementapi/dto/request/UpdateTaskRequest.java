package com.example.taskmanagementapi.dto.request;

import com.example.taskmanagementapi.enums.TaskStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

/**
 * @author : Nikolai Degtiarev
 * created : 06.03.26
 *
 *
 **/
@Data
public class UpdateTaskRequest {
    @NotBlank
    @Size(min = 3, max = 100)
    private String title;

    @Size(max = 500)
    private String description;

    @NotNull
    private TaskStatus status;

    @Future
    private LocalDate dueDate;
}

