package com.example.practice.lab2;

import com.example.practice.OrderEvent;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Lab 2 · Producer with KafkaTemplate and a REST endpoint.  Run: ./lab 2
@Profile("lab2")
@RestController
@RequestMapping("/orders")
class OrderController {
    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    // TODO 1: add a final KafkaTemplate<String, OrderEvent> field
    //         and set it from the constructor.

    @PostMapping
    ResponseEntity<String> place(@RequestBody OrderEvent in) {
        var event = new OrderEvent(UUID.randomUUID().toString(), in.orderId(),
                                   in.customerId(), in.amount(), "PLACED");

        // TODO 2: send the event to the "orders" topic, keyed by event.orderId().

        // TODO 3: send() returns a CompletableFuture<SendResult>. In whenComplete,
        //         log the error if it failed, or the partition and offset if it worked.

        return ResponseEntity.accepted().body(event.eventId());
    }
}
