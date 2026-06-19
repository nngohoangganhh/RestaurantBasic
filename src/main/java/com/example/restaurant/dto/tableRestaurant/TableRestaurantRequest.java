package com.example.restaurant.dto.tableRestaurant;

import com.example.restaurant.entity.enums.TableStatus;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
