package com.example.ordersservice.infrastructure.config;

import com.example.ordersservice.domain.ports.in.OrderUseCase;
import com.example.ordersservice.domain.ports.out.OrderRepositoryPort;
import com.example.ordersservice.domain.usecase.OrderUseCaseImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public OrderUseCase orderUseCase(OrderRepositoryPort orderRepositoryPort) {
        return new OrderUseCaseImpl(orderRepositoryPort);
    }
}
