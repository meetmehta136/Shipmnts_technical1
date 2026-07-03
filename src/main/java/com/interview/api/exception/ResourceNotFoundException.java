package com.interview.api.exception;

/**
 * Throw this whenever a lookup by id (or any unique field) comes back empty.
 * The GlobalExceptionHandler turns this into a 404 automatically — you never
 * write a 404 ResponseEntity by hand in a controller/service.
 *
 * Usage:
 *   Task task = taskRepository.findById(id)
 *       .orElseThrow(() -> new ResourceNotFoundException("Task not found with id " + id));
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
