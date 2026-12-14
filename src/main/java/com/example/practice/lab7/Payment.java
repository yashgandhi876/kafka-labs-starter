package com.example.practice.lab7;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import java.time.Instant;

// Lab 7 boilerplate (ready-made): one row per charge.
@Entity
public class Payment {
    @Id @GeneratedValue Long id;
    String orderId;
    double amount;
    Instant chargedAt = Instant.now();

    protected Payment() {}
    public Payment(String orderId, double amount) { this.orderId = orderId; this.amount = amount; }
}
