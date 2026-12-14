package com.example.practice.lab4;

import com.example.practice.OrderEvent;
import java.util.List;
import java.util.UUID;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Lab 4 · Ordering by key, and how to break it.  Run: ./lab 4
// Then: curl -X POST 'localhost:8080/orders/simulate?keyed=true'   (and keyed=false)
@Profile("lab4")
@RestController
@RequestMapping("/orders")
class OrderingLab {
    private static final Logger log = LoggerFactory.getLogger(OrderingLab.class);
    private final KafkaTemplate<String, OrderEvent> kafka;
    OrderingLab(KafkaTemplate<String, OrderEvent> kafka) { this.kafka = kafka; }

    @PostMapping("/simulate")
    void simulate(@RequestParam(defaultValue = "true") boolean keyed) {
        // TODO 1: for each status PLACED, PAID, PACKED, SHIPPED,
        //         send one event for each order o-1, o-2, o-3 (interleaved).
        //         Key by the order id when keyed is true, otherwise use a null key.
    }

    // TODO 2: listen to "orders" in group "tracking" with concurrency = "3".
    //         Log the thread name, partition, order id and status.
    void track(ConsumerRecord<String, OrderEvent> r) {
    }
}
