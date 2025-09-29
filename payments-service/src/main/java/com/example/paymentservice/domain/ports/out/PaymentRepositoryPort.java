package com.example.paymentservice.domain.ports.out;

import com.example.paymentservice.domain.model.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentRepositoryPort {
    Payment save(Payment payment);
    List<Payment> findAll();
    Optional<Payment> findById(Long id);
}
