package com.example.practice.lab7;

import com.example.practice.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Lab 7 · Idempotent consumer with a database.  Run: ./lab 7
@Profile("lab7")
@Service
public class BillingService {
    private static final Logger log = LoggerFactory.getLogger(BillingService.class);
    private final ProcessedEventRepo processed;
    private final PaymentRepo payments;

    BillingService(ProcessedEventRepo processed, PaymentRepo payments) {
        this.processed = processed;
        this.payments = payments;
    }

    // TODO 2: in ONE transaction: if the eventId was already processed, return false.
    //         Otherwise save a ProcessedEvent (saveAndFlush) and a Payment, then return true.
    public boolean charge(OrderEvent e) {
        return false;
    }

    // TODO 3: listen to "orders" in group "billing". Call charge(e) and log
    //         "duplicate, skipping" when it returns false or throws
    //         DataIntegrityViolationException (two threads raced on the same event).
    void bill(OrderEvent e) {
    }
}
