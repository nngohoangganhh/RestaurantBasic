package com.example.restaurant.mapper;

import com.example.restaurant.dto.tableRestaurant.TableResponse;
import com.example.restaurant.entity.TableRestaurant;

import org.springframework.stereotype.Component;

@Component
public class TableRestaurantMapper {

    public TableResponse toResponse(TableRestaurant table) {
        if (table == null) {
            return null;
        }

        TableResponse response = new TableResponse();
        response.setId(table.getId());
        response.setTableNumber(table.getTableNumber());
        response.setCapacity(table.getCapacity());
        response.setStatus(table.getStatus());
        response.setCreatedAt(table.getCreateAt());
        response.setUpdatedAt(table.getUpdateAt());
        return response;
    }
}
