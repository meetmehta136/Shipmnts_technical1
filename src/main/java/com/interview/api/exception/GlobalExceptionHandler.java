package com.interview.api.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * ONE place that converts exceptions into the correct HTTP status code.
 * You never write try/catch or manual ResponseEntity error-building inside
 * a controller — just throw the right exception and this class handles the
 * response shape and status code for the whole app.
 *
 * Wire-up is automatic: @RestControllerAdvice makes Spring apply this to
 * every @RestController with zero extra configuration.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 404 — resource doesn't exist
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, ex.getMessage()));
    }

    // 409 — business-rule conflict (double-booking, oversell, re-assign, etc.)
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> handleConflict(ConflictException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErrorResponse(409, ex.getMessage()));
    }

    // 400 — malformed but shape-valid input (e.g. negative quantity)
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(IllegalArgumentException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(400, ex.getMessage()));
    }

    // 400 — Bean Validation failures on @Valid @RequestBody DTOs.
    // This fires automatically the moment you annotate a DTO field with
    // @NotNull/@NotBlank/@Min/etc. and mark the controller param @Valid —
    // you never check "is this field missing" by hand.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", 400);
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(fe ->
                fieldErrors.put(fe.getField(), fe.getDefaultMessage()));
        body.put("errors", fieldErrors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    // 409 — duplicate/constraint violation caught at the DB level, e.g. a
    // unique column (email, isbn, registrationNumber...) that already exists.
    // ON THE DAY: nothing to add here. This fires automatically the moment
    // any @Column(unique = true) is violated on save() — without this
    // handler that exception falls through to the generic 500 handler below
    // and looks like a crash instead of a clean, expected conflict.
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrity(DataIntegrityViolationException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErrorResponse(409, "Duplicate value or constraint violation"));
    }

    // 400 — a path variable or query param couldn't be converted to the
    // expected type, e.g. GET /products/abc where {id} expects a Long.
    // ON THE DAY: nothing to add here. Without this handler, Spring still
    // returns 400, but as an HTML whitelabel error page instead of your
    // JSON error shape — inconsistent with every other error response.
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(400, "Invalid value for parameter '" + ex.getName() + "'"));
    }

    // 500 — anything unhandled. Last resort safety net.
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, "Unexpected error: " + ex.getMessage()));
    }
}
