package com.example.practice.lab7;

import org.springframework.data.jpa.repository.JpaRepository;

// Lab 7 boilerplate (ready-made). Lab 11's test uses countByOrderId.
public interface PaymentRepo extends JpaRepository<Payment, Long> {
    long countByOrderId(String orderId);
}
