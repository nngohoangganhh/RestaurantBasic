package com.example.restaurant.mapper;

import com.example.restaurant.dto.order.OrderResponse;
import com.example.restaurant.entity.Order;
import org.springframework.stereotype.Component;


// private UUID id;
//    private int tableName;
//    private String status;
//    private double totalAmount;
//    private String note;
@Component
public class OrderMapper {
   public OrderResponse toResponse(Order order){
       OrderResponse orderResponse = new OrderResponse();
       orderResponse.setId(order.getId());
   }
}
