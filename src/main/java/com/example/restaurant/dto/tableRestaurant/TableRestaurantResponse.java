package com.example.restaurant.dto.tableRestaurant;


import com.example.restaurant.enums.TableStatus;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class TableRestaurantResponse {

    private UUID id;

    private int tableNumber;

    private int capacity;

    private TableStatus status;
}