package com.example.ordersservice.domain.ports.in;

import com.example.ordersservice.domain.model.Order;
import com.example.ordersservice.domain.model.OrderStatus;

import java.util.List;
import java.util.Optional;

public interface OrderUseCase {
    Order createOrder(Order order);
    List<Order> getAllOrders();
    Optional<Order> getOrderById(Long id);
    Optional<Order> updateOrderStatus(Long id, OrderStatus status);
}
