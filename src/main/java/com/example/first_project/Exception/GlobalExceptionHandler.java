package com.example.first_project.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private Map<String, Object> buildResponse(HttpStatus status, String error, String message) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", status.value());
        body.put("error", error);
        body.put("message", message);
        return body;
    }

    // User exceptions
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleUserNotFound(UserNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(buildResponse(HttpStatus.NOT_FOUND, "User Not Found", ex.getMessage()));
    }

    @ExceptionHandler(EmailAlreadyRegisteredException.class)
    public ResponseEntity<Map<String, Object>> handleEmailAlreadyRegistered(EmailAlreadyRegisteredException ex) {
        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE)
                .body(buildResponse(HttpStatus.NOT_ACCEPTABLE, "Email Already Registered", ex.getMessage()));
    }

    @ExceptionHandler(UserAlreadyExistsWithUserNameException.class)
    public ResponseEntity<Map<String, Object>> handleUserAlreadyExistsWithUserName(UserAlreadyExistsWithUserNameException ex) {
        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE)
                .body(buildResponse(HttpStatus.NOT_ACCEPTABLE, "Username Already Exists", ex.getMessage()));
    }

    // Order exceptions
    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleOrderNotFound(OrderNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(buildResponse(HttpStatus.NOT_FOUND, "Order Not Found", ex.getMessage()));
    }

    @ExceptionHandler(NoOrdersFoundForUserException.class)
    public ResponseEntity<Map<String, Object>> handleNoOrdersFoundForUser(NoOrdersFoundForUserException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(buildResponse(HttpStatus.NOT_FOUND, "No Orders Found For User", ex.getMessage()));
    }

    // Generic fallback
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleRuntime(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", ex.getMessage()));
    }
}
