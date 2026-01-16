#!/bin/bash

until kafka-topics.sh --bootstrap-server kafka:9094 --list > /dev/null 2>&1; do
  echo "Kafka not ready yet..."
  sleep 2
done

kafka-topics.sh --create --topic test --bootstrap-server localhost:9094 --partitions 1 --replication-factor 1

kafka-acls.sh --bootstrap-server localhost:9094 --add --allow-principal User:alice --operation Write --topic test
kafka-acls.sh --bootstrap-server localhost:9094 --add --allow-principal User:bob --operation Read --topic test
