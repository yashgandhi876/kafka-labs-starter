package com.example.practice;

/** The one record type every lab uses (Lab 0). */
public record OrderEvent(String eventId, String orderId, String customerId,
                         double amount, String status) {}
