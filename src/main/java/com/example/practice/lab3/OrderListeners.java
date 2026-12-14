package com.example.practice.lab3;

import com.example.practice.OrderEvent;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

// Lab 3 · Listeners and consumer groups.  Run: ./lab 3   (second copy: ./lab 3 --server.port=8081)
@Profile("lab3")
@Component
class OrderListeners {
    private static final Logger log = LoggerFactory.getLogger(OrderListeners.class);

    // TODO 1: listen to "orders" in group "billing".
    //         Log the partition, offset and order id from the ConsumerRecord.
    void bill(ConsumerRecord<String, OrderEvent> rec) {
    }

    // TODO 2: listen to "orders" in a second group, "analytics".
    //         Log the order id and amount.
    void analyse(OrderEvent e) {
    }
}
