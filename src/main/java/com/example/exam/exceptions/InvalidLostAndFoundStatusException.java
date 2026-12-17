package com.example.exam.exceptions;

public class InvalidLostAndFoundStatusException extends RuntimeException {
    public InvalidLostAndFoundStatusException(String message) {
        super(message);
    }
}
