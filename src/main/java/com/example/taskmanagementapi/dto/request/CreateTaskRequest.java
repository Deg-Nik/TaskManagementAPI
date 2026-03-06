package com.example.taskmanagementapi.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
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
public class CreateTaskRequest {

    @NotBlank(message = "Название обязательно")
    @Size(min = 3, max = 100, message = "Название от 3 до 100 символов")
    private String title;

    @Size(max = 500, message = "Описание максимум 500 символов")
    private String description;

    @Future(message = "Срок должен быть в будущем")
    private LocalDate dueDate;
}
