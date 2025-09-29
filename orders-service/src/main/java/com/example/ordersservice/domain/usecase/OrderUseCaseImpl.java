package com.example.ordersservice.domain.usecase;

import com.example.ordersservice.domain.model.Order;
import com.example.ordersservice.domain.model.OrderStatus;
import com.example.ordersservice.domain.ports.in.OrderUseCase;
import com.example.ordersservice.domain.ports.out.OrderRepositoryPort;

import java.util.List;
import java.util.Optional;

public class OrderUseCaseImpl implements OrderUseCase {

    private final OrderRepositoryPort orderRepositoryPort;

    public OrderUseCaseImpl(OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public Order createOrder(Order order) {
        order.setStatus(OrderStatus.CREATED);
        return orderRepositoryPort.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepositoryPort.findAll();
    }

    @Override
    public Optional<Order> getOrderById(Long id) {
        return orderRepositoryPort.findById(id);
    }

    @Override
    public Optional<Order> updateOrderStatus(Long id, OrderStatus status) {
        return orderRepositoryPort.findById(id).map(order -> {
            order.setStatus(status);
            return orderRepositoryPort.save(order);
        });
    }
}
