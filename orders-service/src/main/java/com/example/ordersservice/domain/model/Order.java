package com.example.ordersservice.domain.model;

import java.math.BigDecimal;

public class Order {
    private Long id;
    private Long userId;
    private BigDecimal total;
    private OrderStatus status;

    public Order(Long id, Long userId, BigDecimal total, OrderStatus status) {
        this.id = id;
        this.userId = userId;
        this.total = total;
        this.status = status;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
