package com.example.restaurant.dto.payment;

import jakarta.persistence.Column;

import java.time.LocalDateTime;
import java.util.UUID;

public class PaymentResponse {
    private UUID orderId;
    private double amount;
    private String method;
    private String status;
    private String transactionCode;
    private String note;
    private LocalDateTime paidAt;
}
