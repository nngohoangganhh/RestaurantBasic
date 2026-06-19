package com.example.restaurant.service;

import com.example.restaurant.dto.tableRestaurant.TableRestaurantRequest;
import com.example.restaurant.dto.tableRestaurant.TableRestaurantResponse;
import com.example.restaurant.dto.tableRestaurant.UpdateStatusRequest;

import java.util.List;
import java.util.UUID;

public interface TableRestaurantService {
     List<TableRestaurantResponse> getTableRestaurant();

     TableRestaurantResponse findTable(UUID id);

     TableRestaurantResponse createTable(TableRestaurantRequest request);

    TableRestaurantResponse updateStatus(UpdateStatusRequest request, UUID id);


}

