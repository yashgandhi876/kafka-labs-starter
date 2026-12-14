package com.example.practice;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/** Lab 0: Spring creates these topics on startup if they are missing. */
@Configuration
class Topics {
    @Bean NewTopic orders()         { return TopicBuilder.name("orders").partitions(3).replicas(1).build(); }
    @Bean NewTopic ordersDlt()      { return TopicBuilder.name("orders-dlt").partitions(3).replicas(1).build(); }
    @Bean NewTopic payments()       { return TopicBuilder.name("payments").partitions(3).replicas(1).build(); }
    @Bean NewTopic ordersEnriched() { return TopicBuilder.name("orders-enriched").partitions(3).replicas(1).build(); }
    @Bean NewTopic customerTotals() { return TopicBuilder.name("customer-totals").partitions(3).replicas(1).build(); }
}
