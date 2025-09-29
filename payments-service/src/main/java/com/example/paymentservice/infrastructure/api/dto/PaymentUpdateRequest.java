package com.example.paymentservice.infrastructure.api.dto;

import com.example.paymentservice.domain.model.PaymentStatus;

public class PaymentUpdateRequest {
    private PaymentStatus status;

    // Getters and Setters

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
