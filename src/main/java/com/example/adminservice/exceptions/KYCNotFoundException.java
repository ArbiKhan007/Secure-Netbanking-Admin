package com.example.adminservice.exceptions;

public class KYCNotFoundException extends RuntimeException {
    public KYCNotFoundException(String message) {
        super(message);
    }
}