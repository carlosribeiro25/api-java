package com.example.appSpring_boot.exceptions;

public class DuplicateData extends RuntimeException {
    public DuplicateData(String message) {
        super(message);
    }
}
