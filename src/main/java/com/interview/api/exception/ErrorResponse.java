package com.interview.api.exception;

import java.time.Instant;

/**
 * The uniform JSON shape every error returns, e.g.:
 * { "status": 404, "message": "Task not found with id 99", "timestamp": "..." }
 * Having one consistent error shape is something interviewers explicitly
 * notice — it means every endpoint fails predictably.
 */
public class ErrorResponse {
    private int status;
    private String message;
    private Instant timestamp = Instant.now();

    public ErrorResponse(int status, String message) {
        this.status = status;
        this.message = message;
    }

    public int getStatus() { return status; }
    public String getMessage() { return message; }
    public Instant getTimestamp() { return timestamp; }
}
