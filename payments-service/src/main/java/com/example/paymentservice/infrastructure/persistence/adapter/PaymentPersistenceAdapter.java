package com.example.paymentservice.infrastructure.persistence.adapter;

import com.example.paymentservice.domain.model.Payment;
import com.example.paymentservice.domain.ports.out.PaymentRepositoryPort;
import com.example.paymentservice.infrastructure.persistence.mapper.PaymentPersistenceMapper;
import com.example.paymentservice.infrastructure.persistence.repository.PaymentJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class PaymentPersistenceAdapter implements PaymentRepositoryPort {

    private final PaymentJpaRepository paymentJpaRepository;
    private final PaymentPersistenceMapper paymentPersistenceMapper;

    public PaymentPersistenceAdapter(PaymentJpaRepository paymentJpaRepository, PaymentPersistenceMapper paymentPersistenceMapper) {
        this.paymentJpaRepository = paymentJpaRepository;
        this.paymentPersistenceMapper = paymentPersistenceMapper;
    }

    @Override
    public Payment save(Payment payment) {
        return paymentPersistenceMapper.toDomain(paymentJpaRepository.save(paymentPersistenceMapper.toEntity(payment)));
    }

    @Override
    public Optional<Payment> findById(Long id) {
        return paymentJpaRepository.findById(id).map(paymentPersistenceMapper::toDomain);
    }

    @Override
    public List<Payment> findAll() {
        return paymentJpaRepository.findAll().stream().map(paymentPersistenceMapper::toDomain).collect(Collectors.toList());
    }
}
