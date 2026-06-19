package com.example.restaurant.exception;

import java.util.UUID;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(UUID id) {
        super("Không tìm thấy category với id: "+id);
    }
}
