package com.example.exam.exceptions;

public class InvalidRoomStatusException extends RuntimeException {
    public InvalidRoomStatusException(String message) {
        super(message);
    }
}
