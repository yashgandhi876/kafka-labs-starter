package com.example.practice.lab8;

import com.example.practice.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.annotation.BackOff;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

// Lab 8 · Non-blocking retries with @RetryableTopic.  Run: ./lab 8
// Send to "payments" with the ready-made POST /payments in PaymentApi.java (see README).
@Profile("lab8")
@Component
class PaymentListener {
    private static final Logger log = LoggerFactory.getLogger(PaymentListener.class);

    // TODO 1: listen to "payments" in group "payments" with @RetryableTopic:
    //         4 attempts, back-off 1 s doubling, and don't retry IllegalArgumentException.
    // TODO 2: log which topic the attempt came from (KafkaHeaders.RECEIVED_TOPIC),
    //         and throw IllegalStateException when customerId starts with "x".
    void pay(OrderEvent e) {
    }

    // TODO 3: add a @DltHandler method that logs the order you gave up on.
}
