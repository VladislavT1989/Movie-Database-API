package com.vladt.moviedatabaseapi.exceptions;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String dataType, String fieldName, Object fieldValue) {
        super(String.format("%s not found with %s : '%s'", dataType, fieldName, fieldValue));
    }
}
