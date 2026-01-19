from kafka import KafkaProducer
import json
import time
import random
import uuid

BROKER = 'kafka:9092'
TOPIC = 'events'
KEY_RANGE = (1, 5)
DELAY = 1

def create_producer():
    while True:
        try:
            producer = KafkaProducer(
                bootstrap_servers=BROKER,
                key_serializer=lambda k: str(k).encode('utf-8'),
                value_serializer=lambda v: v.encode('utf-8')
            )
            return producer
        except Exception as e:
            print(f"Kafka not ready, retrying in 5... {e}")
            time.sleep(5)

producer = create_producer()

try:
    while True:
        key = random.randint(*KEY_RANGE)
        value = str(uuid.uuid4())
        producer.send(TOPIC, key=key, value=value)
        print(f"Sent → key={key}, value={value}")
        time.sleep(DELAY)
except KeyboardInterrupt:
    print("\nStopped manually")
