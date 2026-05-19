package com.demoproject.dreamshoppers.service.order;

import com.demoproject.dreamshoppers.dto.OrderDto;
import com.demoproject.dreamshoppers.model.Order;

import java.util.List;

public interface IOrderService {

    Order placeOrder(Long userId);
    Order getOrder(Long orderId);
    OrderDto convertToDto(Order order);
    List<Order> getOrderByUserId(Long userId);
}
