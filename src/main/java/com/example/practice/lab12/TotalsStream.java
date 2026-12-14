package com.example.practice.lab12;

import com.example.practice.OrderEvent;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.Grouped;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.kstream.Produced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import org.springframework.kafka.support.serializer.JacksonJsonSerde;

// Lab 12 · Kafka Streams: running total per customer.  Run: ./lab 12
@Profile("lab12")
@Configuration
@EnableKafkaStreams
class TotalsStream {

    @Bean
    KStream<String, OrderEvent> totals(StreamsBuilder builder) {
        var orderSerde = new JacksonJsonSerde<>(OrderEvent.class);
        KStream<String, OrderEvent> orders =
            builder.stream("orders", Consumed.with(Serdes.String(), orderSerde));

        // TODO: re-key by customerId (selectKey), keep only the amount (mapValues),
        //       groupByKey with Grouped.with(Serdes.String(), Serdes.Double()),
        //       reduce(Double::sum, Materialized.as("customer-totals-store")),
        //       then toStream().to("customer-totals", Produced.with(Serdes.String(), Serdes.Double())).

        return orders;
    }
}
