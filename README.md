# Kafka labs starter

Starter project for the hands-on labs in the
[Kafka Field Guide](https://yashgandhi.app/kafka-field-guide/#practice).
Spring Boot 4.2, Spring for Apache Kafka 4.2, Java 21, Kafka 4.2 (KRaft, no ZooKeeper).

## Start in one click

[![Open in GitHub Codespaces](https://github.com/codespaces/badge.svg)](https://codespaces.new/yashgandhi876/kafka-labs-starter?quickstart=1)

The codespace comes with Java 21, Maven and Docker. Kafka starts by itself,
so Lab 0 is already done for you. Wait for the terminal to finish its setup
the first time (about 3 minutes), then run a lab.

Free GitHub accounts get 120 core-hours a month. This codespace uses the
2-core machine, so that's about 60 hours of practice. Stop it when you're done: **Codespaces → Stop**.

## Run a lab

```bash
./lab 2                          # runs the app with the lab2 profile
./lab 3 --server.port=8081       # a second copy, for the consumer-group labs
./lab 11                         # lab 11 is an integration test
```

Each lab lives in its own package, `src/main/java/com/example/practice/labN/`.
Open it, fill in the `TODO`s, and run it. The guide explains what to observe;
the solutions are on the guide's page under **Show solution**.

## Send orders

```bash
curl -X POST localhost:8080/orders -H 'Content-Type: application/json' \
  -d '{"orderId":"o-1","customerId":"c-9","amount":499.0}'
```

From lab 3 on, `POST /orders` is ready-made (`common/OrderApi.java`), so later labs
don't depend on your lab 2 code. In lab 2 you write it yourself.
Lab 8 has a ready-made `POST /payments` for the `payments` topic.

## Kafka command-line tools

`kt` runs a Kafka CLI tool inside the Kafka container:

```bash
kt kafka-topics.sh --bootstrap-server localhost:9092 --list
kt kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic orders --from-beginning
```

## On your own machine

You need Java 21 and Docker. On Windows, use WSL 2 and keep the project inside WSL
(for example in `~`), not under `/mnt/c`.

The easy way: copy the setup prompt from the
[guide's starter section](https://yashgandhi.app/kafka-field-guide/#agent-prompt)
into Claude Code or Codex. It clones this repo, starts Kafka, checks that a lab runs,
and leaves the TODOs for you.

By hand (after unzipping, run `chmod +x mvnw lab` once):

```bash
docker compose up -d
kt() { if [ -t 0 ] && [ -t 1 ]; then docker exec -it kafka /opt/kafka/bin/"$@"; else docker exec -i kafka /opt/kafka/bin/"$@"; fi; }
./lab 2
```

## What's ready-made

| File | What it is |
|---|---|
| `OrderEvent.java`, `Topics.java`, `application.yml` | Lab 0: the record and topics every lab uses |
| `application-lab6.yml`, `-lab10.yml`, `-lab12.yml` | Per-lab config switched on by `./lab N` |
| `common/OrderApi.java` | `POST /orders` for labs 3 to 12 |
| `lab7/Payment.java`, `PaymentRepo.java` | The table lab 7 writes to and lab 11 checks |
| `lab8/PaymentApi.java` | `POST /payments` for lab 8 |

## Notes for Spring Kafka 4

- JSON uses `JacksonJsonSerializer` / `JacksonJsonDeserializer` / `JacksonJsonSerde` (Jackson 3).
- The default dead-letter topic is `<topic>-dlt` (for example `orders-dlt`).
- `@RetryableTopic` uses `backOff = @BackOff(...)` from `org.springframework.kafka.annotation`.
