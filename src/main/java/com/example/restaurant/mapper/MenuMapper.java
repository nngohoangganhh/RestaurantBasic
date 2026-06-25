package com.example.restaurant.mapper;

import com.example.restaurant.dto.menu.MenuResponse;
import com.example.restaurant.entity.Menu;
import com.example.restaurant.service.MenuService;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class MenuMapper {
//    private UUID id;
//    private String name;
//    private String description;
//    private BigDecimal price;
//    private UUID categoryId;
//    private String categoryName;  // Tên danh mục (lấy từ category.name)
//    private Boolean available;
//    private LocalDateTime createdAt;
//    private LocalDateTime updatedAt;


    public MenuResponse toResponse(Menu menu){
        MenuResponse menuResponse = new MenuResponse();
        menuResponse.setId(menu.getId());
        menuResponse.setName(menu.getName());
        menuResponse.setDescription(menu.getDescription());
        menuResponse.setPrice(menu.getPrice());
        menuResponse.setAvailable(menu.isAvailable());
        menuResponse.setUpdatedAt(menu.getCreateAt());
        menuResponse.setCreatedAt(menu.getCreateAt());
        return menuResponse;
    }
}
