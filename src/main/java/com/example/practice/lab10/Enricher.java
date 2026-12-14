package com.example.practice.lab10;

import com.example.practice.OrderEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

// Lab 10 · Exactly-once with Kafka transactions.  Run: ./lab 10
// application-lab10.yml already sets transaction-id-prefix and read_committed.
@Profile("lab10")
@Component
class Enricher {
    private final KafkaTemplate<String, OrderEvent> kafka;
    Enricher(KafkaTemplate<String, OrderEvent> kafka) { this.kafka = kafka; }

    // TODO 1: listen to "orders" in group "enricher".
    // TODO 2: send a copy with amount * 1.18 and status "ENRICHED" to "orders-enriched",
    //         then call kafka.flush() so the record reaches the broker before any abort
    //         (otherwise an aborted record may never leave your app and you can't see it).
    // TODO 3: AFTER sending, throw IllegalStateException when amount > 10_000.
    //         Then compare the two console consumers from the guide.
    void enrich(OrderEvent e) {
    }
}
