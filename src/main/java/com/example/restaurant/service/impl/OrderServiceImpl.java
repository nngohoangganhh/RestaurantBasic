package com.example.restaurant.service.impl;

import com.example.restaurant.dto.order.OrderRequest;
import com.example.restaurant.dto.order.OrderResponse;
import com.example.restaurant.repository.OrderRepository;
import com.example.restaurant.service.OrderService;

import lombok.AllArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    @Override
    public List<OrderResponse> getOrders() {
//    return orderRepository.findAll().stream().map();
        return null;
    }

    @Override
    public OrderResponse createOrder(OrderRequest request) {
        return null;
    }

    @Override
    public OrderResponse updateOrder(OrderRequest request, UUID id) {
        return null;
    }

    @Override
    public void deleteOrder(UUID id) {}
}
