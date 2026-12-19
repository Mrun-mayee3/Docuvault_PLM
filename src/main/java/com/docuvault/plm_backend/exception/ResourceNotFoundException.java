package com.docuvault.plm_backend.exception;


// Custom Exception
public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
