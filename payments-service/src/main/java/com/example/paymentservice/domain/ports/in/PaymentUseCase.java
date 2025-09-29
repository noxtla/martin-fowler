package com.example.paymentservice.domain.ports.in;

import com.example.paymentservice.domain.model.Payment;
import com.example.paymentservice.domain.model.PaymentStatus;

import java.util.List;
import java.util.Optional;

public interface PaymentUseCase {
    Payment processPayment(Payment payment);
    Optional<Payment> getPaymentById(Long id);
    List<Payment> getAllPayments();
    Optional<Payment> updatePaymentStatus(Long id, PaymentStatus status);
}
