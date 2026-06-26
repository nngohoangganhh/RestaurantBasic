package com.example.restaurant.dto.tableRestaurant;


import com.example.restaurant.enums.TableStatus;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class TableResponse {

    private UUID id;
    private int tableNumber;
    private int capacity;
    private TableStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}