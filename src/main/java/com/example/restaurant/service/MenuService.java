package com.example.restaurant.service;

import com.example.restaurant.dto.category.CategoryRequest;
import com.example.restaurant.dto.menu.MenuRequest;
import com.example.restaurant.dto.menu.MenuResponse;
import com.example.restaurant.entity.Menu;

import java.util.List;
import java.util.UUID;

public interface MenuService {
    List<MenuResponse> getMenu();

    MenuResponse createMenu(MenuRequest request);

    MenuResponse updateMenu(MenuRequest request, UUID id);

    void deleteMenu(UUID id);
}
