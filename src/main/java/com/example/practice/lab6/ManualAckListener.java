package com.example.practice.lab6;

import com.example.practice.OrderEvent;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

// Lab 6 · Manual acknowledgment.  Run: ./lab 6   (application-lab6.yml sets ack-mode: manual_immediate)
@Profile("lab6")
@Component
class ManualAckListener {
    private static final Logger log = LoggerFactory.getLogger(ManualAckListener.class);

    // TODO 1: listen to "orders" in group "billing-manual".
    // TODO 2: add an Acknowledgment parameter. Log, sleep 10 seconds,
    //         then call acknowledge(). Kill the app (kill -9) during the sleep.
    void bill(ConsumerRecord<String, OrderEvent> r) throws InterruptedException {
    }
}
