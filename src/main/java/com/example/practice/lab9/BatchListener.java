package com.example.practice.lab9;

import java.util.List;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

// Lab 9 · Batch listener, concurrency and consumer lag.  Run: ./lab 9
// First fill the "clicks" topic with the perf-test command from the guide.
@Profile("lab9")
@Component
class BatchListener {
    private static final Logger log = LoggerFactory.getLogger(BatchListener.class);

    // TODO 1: listen to "clicks" in group "clicks" as a batch listener (batch = "true").
    // TODO 2: start with concurrency = "1", then try 3, 6 and 8.
    // TODO 3: set max.poll.records=1000 and a StringDeserializer for the value
    //         with the listener's properties attribute (perf-test records are not JSON).
    // TODO 4: sleep 50 ms per batch (a fake slow database) and log the batch size.
    void onBatch(List<ConsumerRecord<String, String>> batch) throws InterruptedException {
    }
}
