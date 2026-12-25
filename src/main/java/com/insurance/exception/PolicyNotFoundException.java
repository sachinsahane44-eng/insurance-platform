package com.insurance.exception;

public class PolicyNotFoundException extends Exception {
    private static final long serialVersionUID = 1L;

    public PolicyNotFoundException(String message) {
        super(message);
    }

    public PolicyNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
