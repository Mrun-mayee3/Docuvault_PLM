package com.docuvault.plm_backend.exception;

// Custom Exception
public class PartLockedException extends RuntimeException {
    public PartLockedException(String message) {
        super(message);
    }
}
