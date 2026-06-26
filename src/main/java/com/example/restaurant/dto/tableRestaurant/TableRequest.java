package com.example.restaurant.dto.tableRestaurant;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TableRequest {
    @NotNull(message = "Số bàn không được bỏ trống ")
    @Min(value = 1, message = "số bàn phải lớn hơn 0 ")
    private Integer tableNumber;

    @NotNull(message = "Sức chứa không được bỏ trống ")
    @Min(value = 1, message = "sức chứa phải lớn hơn 0 ")
    private Integer capacity;


}
