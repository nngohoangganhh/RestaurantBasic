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

    public MenuResponse toResponse(Menu menu) {
        if (menu == null){
            return null;
        }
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
