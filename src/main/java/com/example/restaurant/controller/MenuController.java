package com.example.restaurant.controller;

import com.example.restaurant.dto.menu.MenuRequest;
import com.example.restaurant.dto.menu.MenuResponse;
import com.example.restaurant.entity.Menu;
import com.example.restaurant.service.impl.MenuServiceImpl;

import lombok.AllArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RequestMapping("/api/v1")
@RestController
public class MenuController {
    private final MenuServiceImpl menuServiceImpl;

    @GetMapping("/menu")
    public List<MenuResponse> getMenu() {
        return menuServiceImpl.getMenu();
    }

    @PostMapping("/menu")
    public MenuResponse createMenu(@RequestBody MenuRequest request) {
        return menuServiceImpl.createMenu(request);
    }

    @PutMapping("/menu/{id}")
    public MenuResponse updateMenu(@RequestBody MenuRequest request,@PathVariable UUID id) {
        return menuServiceImpl.updateMenu(request, id);
    }

    @DeleteMapping("/menu/{id}")
    public void deleteMenu(@PathVariable UUID id) {
        menuServiceImpl.deleteMenu(id);
    }
}
