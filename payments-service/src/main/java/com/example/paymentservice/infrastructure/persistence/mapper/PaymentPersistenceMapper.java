package com.example.paymentservice.infrastructure.persistence.mapper;

import com.example.paymentservice.domain.model.Payment;
import com.example.paymentservice.domain.model.PaymentStatus;
import com.example.paymentservice.infrastructure.persistence.entity.PaymentEntity;
import org.springframework.stereotype.Component;

@Component
public class PaymentPersistenceMapper {

    public PaymentEntity toEntity(Payment payment) {
        PaymentEntity entity = new PaymentEntity();
        entity.setId(payment.getId());
        entity.setUserId(payment.getUserId());
        entity.setOrderId(payment.getOrderId());
        entity.setAmount(payment.getAmount());
        entity.setMethod(payment.getMethod());
        entity.setStatus(payment.getStatus().name());
        return entity;
    }

    public Payment toDomain(PaymentEntity entity) {
        return new Payment(
                entity.getId(),
                entity.getUserId(),
                entity.getOrderId(),
                entity.getAmount(),
                entity.getMethod(),
                PaymentStatus.valueOf(entity.getStatus())
        );
    }
}
