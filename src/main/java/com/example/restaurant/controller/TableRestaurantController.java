package com.example.restaurant.controller;

import com.example.restaurant.dto.tableRestaurant.TableRequest;
import com.example.restaurant.dto.tableRestaurant.TableResponse;
import com.example.restaurant.dto.tableRestaurant.UpdateStatusRequest;
import com.example.restaurant.enums.TableStatus;
import com.example.restaurant.service.impl.TableRestaurantServiceImpl;

import jakarta.validation.Valid;

import lombok.AllArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1")
public class TableRestaurantController {
    private final TableRestaurantServiceImpl tableRestaurantServiceImpl;

    @GetMapping("/table")
    public List<TableResponse> getTableRestaurant(TableStatus statusStr) {
        return tableRestaurantServiceImpl.getTableRestaurant(statusStr);
    }

    @GetMapping("/table/{id}")
    public TableResponse findTable(@PathVariable UUID id) {
        return tableRestaurantServiceImpl.findTable(id);
    }

    @PostMapping("/table")
    public TableResponse createTable(@Valid @RequestBody TableRequest request) {
        return tableRestaurantServiceImpl.createTable(request);
    }

    @PatchMapping("/table/{id}")
    public TableResponse updateStatus(
            @RequestBody UpdateStatusRequest request, @PathVariable UUID id) {
        return tableRestaurantServiceImpl.updateStatus(request,id);
    }

}
