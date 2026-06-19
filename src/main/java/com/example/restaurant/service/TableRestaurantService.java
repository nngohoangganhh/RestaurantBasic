package com.example.restaurant.service;

import com.example.restaurant.dto.category.CategoryRequest;
import com.example.restaurant.dto.category.CategoryResponse;
import com.example.restaurant.dto.tableRestaurant.TableRestaurantRequest;
import com.example.restaurant.dto.tableRestaurant.TableRestaurantResponse;

import java.util.List;
import java.util.UUID;

public interface TableRestaurantService {
     List<TableRestaurantResponse> getTableRestaurant();

     TableRestaurantResponse findTable(UUID id);

     TableRestaurantResponse createTable(TableRestaurantRequest request);

     TableRestaurantResponse updateTable(TableRestaurantRequest request, UUID id);



}

