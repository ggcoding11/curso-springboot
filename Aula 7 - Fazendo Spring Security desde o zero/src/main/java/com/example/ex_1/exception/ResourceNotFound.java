package com.example.ex_1.exception;

public class ResourceNotFound extends RuntimeException {
    public ResourceNotFound (String message) {
        super(message);
    }
}
