package com.example.first_project.Exception;

public class NoOrdersFoundForUserException extends RuntimeException {
    public NoOrdersFoundForUserException(Long userId) {
        super("No orders found for user with id: " + userId);
    }
}

