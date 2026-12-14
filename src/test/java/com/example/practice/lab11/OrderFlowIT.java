package com.example.practice.lab11;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

import com.example.practice.lab7.PaymentRepo;
import java.time.Duration;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.kafka.KafkaContainer;
import org.testcontainers.utility.DockerImageName;

// Lab 11 · Integration test with Testcontainers.  Run: ./lab 11
// It runs YOUR lab 7 billing code (profile "lab7") against a real Kafka in Docker.
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
@ActiveProfiles("lab7")
@Testcontainers
class OrderFlowIT {

    // TODO 1: declare a static KafkaContainer (image "apache/kafka:4.2.0")
    //         with @Container and @ServiceConnection.

    @Autowired TestRestTemplate http;
    @Autowired PaymentRepo payments;

    @Test
    void orderIsBilledOnce() {
        // TODO 2: POST an order to /orders (orderId "o-42", customerId "c-1", amount 250.0).

        // TODO 3: wait up to 15 seconds until payments.countByOrderId("o-42") is 1.
    }
}
