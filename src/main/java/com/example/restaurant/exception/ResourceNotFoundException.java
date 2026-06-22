package com.example.restaurant.exception;

import java.util.UUID;

public class ResourceNotFoundException extends RuntimeException {

    // Dùng khi biết tên resource: "Không tìm thấy Menu với id: ..."
    public ResourceNotFoundException(String resourceName, UUID id) {
        super("Không tìm thấy " + resourceName + " với id: " + id);
    }

    // Dùng khi muốn truyền message tuỳ chỉnh hoàn toàn
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
