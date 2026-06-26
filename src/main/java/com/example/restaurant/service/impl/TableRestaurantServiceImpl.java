package com.example.restaurant.service.impl;

import com.example.restaurant.dto.tableRestaurant.TableRequest;
import com.example.restaurant.dto.tableRestaurant.TableResponse;
import com.example.restaurant.dto.tableRestaurant.UpdateStatusRequest;
import com.example.restaurant.entity.TableRestaurant;
import com.example.restaurant.enums.TableStatus;
import com.example.restaurant.exception.BusinessException;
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
    public List<TableResponse> getTableRestaurant(TableStatus status) {
        List<TableRestaurant> tables;
        if (status != null) {
            tables = tableRepository.findByStatus(status);
        } else {
            tables = tableRepository.findAll();
        }
        return tables
                .stream()
                .map(tableRestaurantMapper::toResponse)
                .toList();
    }

    @Override
    public TableResponse findTable(UUID id) {
       TableRestaurant table = tableRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Table", id));
       return tableRestaurantMapper.toResponse(table);
    }

    @Override
    public TableResponse createTable(TableRequest request) {
        if (tableRepository.existsByTableNumber(request.getTableNumber())) {
            throw new BusinessException("Số bàn đã tồn tại:" + request.getTableNumber());
        }
        TableRestaurant table = new TableRestaurant();
        table.setTableNumber(request.getTableNumber());
        table.setCapacity(request.getCapacity());
        table.setStatus(TableStatus.AVAILABLE);
        TableRestaurant createTable = tableRepository.save(table);
        return tableRestaurantMapper.toResponse(createTable);
    }

    @Override
    public TableResponse updateStatus(UpdateStatusRequest request, UUID id) {
        TableRestaurant table = tableRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Table", id));
        table.setStatus(request.getStatus());
        return tableRestaurantMapper.toResponse(table);
    }
}
