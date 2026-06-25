package com.example.restaurant.dto.menu;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class MenuRequest {
    @NotBlank(message = "Tên món không được để trống")
    private String name;

    private String description;  // Không bắt buộc

    @NotNull(message = "Giá món không được để trống")
    @DecimalMin(value = "0.0", message = "Giá phải >= 0")
    private BigDecimal price;

    @NotNull(message = "Danh mục không được để trống")
    private UUID categoryId;

    private String imageUrl;    // Không bắt buộc

    private Boolean available = true;  // Mặc định là đang phục vụ

}


