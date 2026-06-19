package com.example.restaurant.service;

import com.example.restaurant.dto.category.CategoryRequest;
import com.example.restaurant.dto.category.CategoryResponse;
import com.example.restaurant.dto.order.OrderRequest;
import com.example.restaurant.dto.order.OrderResponse;
import com.example.restaurant.entity.Order;

import java.util.List;
import java.util.UUID;

public interface OrderService {
    List<OrderResponse> getOrders();

    OrderResponse createOrder(OrderRequest request);

    OrderResponse updateOrder(OrderRequest request, UUID id);

    void deleteOrder(UUID id);
}

