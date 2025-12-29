from kafka import KafkaConsumer
import json, time

time.sleep(25)

consumer = KafkaConsumer(
    'topic1', 'topic2',
    bootstrap_servers='kafka:9092',
    value_deserializer=lambda m: json.loads(m.decode('utf-8')),
    isolation_level='read_committed',
    auto_offset_reset='earliest',
    enable_auto_commit=True,
    group_id='consumer-group-1'
)

print("Consumer started")
for message in consumer:
    print(f"{message.topic}: {message.value}")
