package com.example.taskmanagementapi.errors;

/**
 * @author : Nikolai Degtiarev
 * created : 06.03.26
 *
 *
 **/
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
