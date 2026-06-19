package com.example.restaurant.mapper;

import com.example.restaurant.dto.menu.MenuResponse;
import com.example.restaurant.entity.Menu;
import com.example.restaurant.service.MenuService;
import org.springframework.stereotype.Component;

@Component
public class MenuMapper {

    public MenuResponse toResponse(Menu menu){
        MenuResponse menuResponse = new MenuResponse();
        menuResponse.setId(menu.getId());
        menuResponse.setName(menu.getName());
        menuResponse.setPrice(menu.getPrice());
        menuResponse.setDescription(menu.getDescription());
        return menuResponse;
    }
}
