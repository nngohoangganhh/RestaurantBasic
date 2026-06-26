package com.example.restaurant.service;

import com.example.restaurant.dto.tableRestaurant.TableRequest;
import com.example.restaurant.dto.tableRestaurant.TableResponse;
import com.example.restaurant.dto.tableRestaurant.UpdateStatusRequest;
import com.example.restaurant.enums.TableStatus;

import java.util.List;
import java.util.UUID;

public interface TableRestaurantService {
    public List<TableResponse> getTableRestaurant(TableStatus status);

    TableResponse findTable(UUID id);

     TableResponse createTable(TableRequest request);

    TableResponse updateStatus(UpdateStatusRequest request, UUID id);


}

