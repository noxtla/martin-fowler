package com.example.paymentservice.application.usecase;

import com.example.paymentservice.domain.model.Payment;
import com.example.paymentservice.domain.model.PaymentStatus;
import com.example.paymentservice.domain.ports.in.PaymentUseCase;
import com.example.paymentservice.domain.ports.out.PaymentRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentUseCaseImpl implements PaymentUseCase {

    private final PaymentRepositoryPort paymentRepositoryPort;

    public PaymentUseCaseImpl(PaymentRepositoryPort paymentRepositoryPort) {
        this.paymentRepositoryPort = paymentRepositoryPort;
    }

    @Override
    public Payment processPayment(Payment payment) {
        payment.setStatus(PaymentStatus.PENDING);
        return paymentRepositoryPort.save(payment);
    }

    @Override
    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepositoryPort.findById(id);
    }

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepositoryPort.findAll();
    }

    @Override
    public Optional<Payment> updatePaymentStatus(Long id, PaymentStatus status) {
        return paymentRepositoryPort.findById(id).map(payment -> {
            payment.setStatus(status);
            return paymentRepositoryPort.save(payment);
        });
    }
}
