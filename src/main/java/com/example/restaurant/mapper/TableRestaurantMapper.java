package com.example.restaurant.mapper;

import com.example.restaurant.dto.tableRestaurant.TableRestaurantResponse;
import com.example.restaurant.entity.TableRestaurant;
import com.example.restaurant.entity.enums.TableStatus;
import org.springframework.stereotype.Component;

@Component
public class TableRestaurantMapper {

    public TableRestaurantResponse toResponse(TableRestaurant table) {
        TableRestaurantResponse response = new TableRestaurantResponse();
        response.setId(table.getId());
        response.setStatus(table.getStatus());
        response.setTableNumber(table.getTableNumber());
        return response;
    }
}
