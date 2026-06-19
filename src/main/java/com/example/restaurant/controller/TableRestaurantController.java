package com.example.restaurant.controller;

import com.example.restaurant.dto.tableRestaurant.TableRestaurantRequest;
import com.example.restaurant.dto.tableRestaurant.TableRestaurantResponse;
import com.example.restaurant.dto.tableRestaurant.UpdateStatusRequest;
import com.example.restaurant.repository.TableRestaurantRepository;
import com.example.restaurant.service.TableRestaurantService;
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
    public List<TableRestaurantResponse> getTableRestaurant() {
        return tableRestaurantServiceImpl.getTableRestaurant();
    }
    @GetMapping("/table")
    public TableRestaurantResponse findTable( @PathVariable UUID id){
        return tableRestaurantServiceImpl.findTable(id);
    }
    @PostMapping("/table")
    public TableRestaurantResponse createTable(@Valid @RequestBody TableRestaurantRequest request) {
        return tableRestaurantServiceImpl.createTable(request);
    }
    @PatchMapping("/table/{id}")
    public TableRestaurantResponse updateStatus(@RequestBody UpdateStatusRequest request , @PathVariable UUID id ){
        return tableRestaurantServiceImpl.updateStatus(request,id);
    }

}
