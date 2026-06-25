package com.example.restaurant.dto.tableRestaurant;

import com.example.restaurant.enums.TableStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TableRestaurantRequest {
    @NotBlank
    private int tableNumber;

    private int capacity;

    private TableStatus status;

}
