#!/usr/bin/env bash
# Runs once when the codespace is created.
set -e
chmod +x mvnw lab
# kt = run a Kafka CLI tool inside the Kafka container (same helper as the guide)
# -it when typing in a terminal (Ctrl+C then stops the tool inside the container too), -i when piped
grep -q 'kt()' ~/.bashrc || cat >> ~/.bashrc <<'BASHRC'
kt() { if [ -t 0 ] && [ -t 1 ]; then docker exec -it kafka /opt/kafka/bin/"$@"; else docker exec -i kafka /opt/kafka/bin/"$@"; fi; }
BASHRC
# Download dependencies now so the first lab starts quickly
./mvnw -q -DskipTests dependency:go-offline || true
