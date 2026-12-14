package com.example.practice.lab5;

import com.example.practice.OrderEvent;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.kafka.support.serializer.DeserializationException;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.util.backoff.FixedBackOff;

// Lab 5 · Poison pills, retries and a dead-letter topic.  Run: ./lab 5
@Profile("lab5")
@Configuration
class ErrorHandlingConfig {
    private static final Logger log = LoggerFactory.getLogger(ErrorHandlingConfig.class);

    // TODO 1: return a DefaultErrorHandler that retries 3 times, 1 second apart,
    //         then publishes to "orders-dlt" with a DeadLetterPublishingRecoverer.
    //         DeserializationException should skip the retries.
    @Bean
    DefaultErrorHandler errorHandler(KafkaTemplate<Object, Object> template) {
        return new DefaultErrorHandler();   // replace this line
    }

    // TODO 2: listen to "orders" in group "billing" and throw an
    //         IllegalStateException when the amount is below zero.
    void bill(OrderEvent e) {
    }

    // TODO 3: listen to "orders-dlt" in group "dlt-inspector" and log the
    //         reason from the KafkaHeaders.DLT_EXCEPTION_MESSAGE header.
    //         A poison record isn't valid JSON, so read the value as a String:
    //         properties = "value.deserializer=org.apache.kafka.common.serialization.StringDeserializer"
    void dlt(ConsumerRecord<String, String> r) {
    }
}
