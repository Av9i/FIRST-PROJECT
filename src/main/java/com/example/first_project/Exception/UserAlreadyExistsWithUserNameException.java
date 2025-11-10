package com.example.first_project.Exception;

public class UserAlreadyExistsWithUserNameException extends RuntimeException {
    public UserAlreadyExistsWithUserNameException(String username) {
        super("User already exists with username: " + username);
    }
}

