package com.example.practice.lab8;

import com.example.practice.OrderEvent;
import java.util.UUID;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// Lab 8 boilerplate (ready-made): POST /payments sends one event to the "payments" topic.
// A customerId starting with "x" is the one your listener should fail on.
@Profile("lab8")
@RestController
class PaymentApi {
    private final KafkaTemplate<String, OrderEvent> kafka;
    PaymentApi(KafkaTemplate<String, OrderEvent> kafka) { this.kafka = kafka; }

    @PostMapping("/payments")
    String pay(@RequestBody OrderEvent in) {
        var e = new OrderEvent(UUID.randomUUID().toString(), in.orderId(), in.customerId(), in.amount(), "PAY");
        kafka.send("payments", e.orderId(), e);
        return e.eventId();
    }
}
