package com.example.restaurant.dto.tableRestaurant;

import com.example.restaurant.enums.TableStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateStatusRequest {
    @NotBlank(message = "Trạng thái bàn không được để trống")
    private TableStatus status;
}
