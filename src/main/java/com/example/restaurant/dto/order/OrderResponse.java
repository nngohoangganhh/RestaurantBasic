package com.example.restaurant.dto.order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrderResponse {

    private UUID id;
    private int tableName;
    private String status;
    private double totalAmount;
    private String note;
}
