package com.example.taskmanagementapi.dto.request;

import com.example.taskmanagementapi.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;

/**
 * @author : Nikolai Degtiarev
 * created : 06.03.26
 *
 *
 **/
public class UpdateStatusRequest {
    @NotNull(message = "Статус обязателен")
    private TaskStatus status;

    public TaskStatus getStatus() {
        return status;
    }
}
