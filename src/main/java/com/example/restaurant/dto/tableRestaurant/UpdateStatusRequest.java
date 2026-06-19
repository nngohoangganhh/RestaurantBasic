package com.example.restaurant.dto.tableRestaurant;

import com.example.restaurant.entity.enums.TableStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateStatusRequest {
    private TableStatus status;
}
