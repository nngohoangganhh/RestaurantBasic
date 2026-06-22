package com.example.restaurant.service.impl;

import com.example.restaurant.dto.tableRestaurant.TableRestaurantRequest;
import com.example.restaurant.dto.tableRestaurant.TableRestaurantResponse;
import com.example.restaurant.dto.tableRestaurant.UpdateStatusRequest;
import com.example.restaurant.entity.TableRestaurant;
import com.example.restaurant.entity.enums.TableStatus;
import com.example.restaurant.exception.ResourceAlreadyExistsException;
import com.example.restaurant.exception.ResourceNotFoundException;
import com.example.restaurant.mapper.TableRestaurantMapper;
import com.example.restaurant.repository.TableRestaurantRepository;
import com.example.restaurant.service.TableRestaurantService;

import lombok.AllArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class TableRestaurantServiceImpl implements TableRestaurantService {
    private final TableRestaurantRepository tableRepository;
    private final TableRestaurantMapper tableRestaurantMapper;

    @Override
    public List<TableRestaurantResponse> getTableRestaurant() {
        return tableRepository.findAll().stream()
                .map(tableRestaurantMapper::toResponse)
                //.map(tableRestaurant -> tableRestaurantMapper.toResponse(tableRestaurant))
                .toList();
    }
    @Override
    public TableRestaurantResponse findTable(UUID id){
       TableRestaurant table = tableRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Table", id));
       return tableRestaurantMapper.toResponse(table);
    }
    @Override
    public TableRestaurantResponse createTable(TableRestaurantRequest request) {
        if (tableRepository.existsByTableNumber(request.getTableNumber())) {
            throw new ResourceAlreadyExistsException("số bàn đã tồn tại ");
        }
        TableRestaurant table = new TableRestaurant();
        table.setTableNumber(request.getTableNumber());
        table.setCapacity(request.getCapacity());
        table.setStatus(TableStatus.AVAILABLE);
        tableRepository.save(table);
        return tableRestaurantMapper.toResponse(table);
    }

    @Override
    public TableRestaurantResponse updateStatus(UpdateStatusRequest request, UUID id) {

        TableRestaurant table =
                tableRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Table", id));
        table.setStatus(request.getStatus());
        tableRepository.save(table);
        return tableRestaurantMapper.toResponse(table);
    }

}
