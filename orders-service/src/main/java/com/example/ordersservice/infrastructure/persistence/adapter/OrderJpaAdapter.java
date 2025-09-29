package com.example.ordersservice.infrastructure.persistence.adapter;

import com.example.ordersservice.domain.model.Order;
import com.example.ordersservice.domain.ports.out.OrderRepositoryPort;
import com.example.ordersservice.infrastructure.persistence.entity.OrderEntity;
import com.example.ordersservice.infrastructure.persistence.repository.OrderJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class OrderJpaAdapter implements OrderRepositoryPort {

    private final OrderJpaRepository orderJpaRepository;

    public OrderJpaAdapter(OrderJpaRepository orderJpaRepository) {
        this.orderJpaRepository = orderJpaRepository;
    }

    @Override
    public Order save(Order order) {
        OrderEntity orderEntity = new OrderEntity(order.getId(), order.getUserId(), order.getTotal(), order.getStatus());
        OrderEntity savedEntity = orderJpaRepository.save(orderEntity);
        return new Order(savedEntity.getId(), savedEntity.getUserId(), savedEntity.getTotal(), savedEntity.getStatus());
    }

    @Override
    public List<Order> findAll() {
        return orderJpaRepository.findAll().stream()
                .map(entity -> new Order(entity.getId(), entity.getUserId(), entity.getTotal(), entity.getStatus()))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Order> findById(Long id) {
        return orderJpaRepository.findById(id)
                .map(entity -> new Order(entity.getId(), entity.getUserId(), entity.getTotal(), entity.getStatus()));
    }
}
