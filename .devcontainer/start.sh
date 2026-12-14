#!/usr/bin/env bash
# Runs every time the codespace starts: wait for Docker, then start Kafka.
for i in $(seq 1 30); do docker info >/dev/null 2>&1 && break; sleep 2; done
docker info >/dev/null 2>&1 || { echo "Docker isn't ready yet. Run: docker compose up -d"; exit 1; }
docker compose up -d
