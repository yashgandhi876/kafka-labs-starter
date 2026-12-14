package com.example.practice.common;

import com.example.practice.OrderEvent;
import java.util.UUID;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Ready-made POST /orders, so labs 3 to 12 have a way to send orders.
 * It is switched off in lab 2, where you write this endpoint yourself.
 */
@Profile("!lab2")
@RestController
@RequestMapping("/orders")
class OrderApi {
    private final KafkaTemplate<String, OrderEvent> kafka;
    OrderApi(KafkaTemplate<String, OrderEvent> kafka) { this.kafka = kafka; }

    @PostMapping
    ResponseEntity<String> place(@RequestBody OrderEvent in) {
        var event = new OrderEvent(UUID.randomUUID().toString(), in.orderId(),
                                   in.customerId(), in.amount(), "PLACED");
        if (kafka.isTransactional()) {
            // Lab 10 turns on transactions: every send must then run inside one.
            kafka.executeInTransaction(t -> t.send("orders", event.orderId(), event));
        } else {
            kafka.send("orders", event.orderId(), event);
        }
        return ResponseEntity.accepted().body(event.eventId());
    }
}
