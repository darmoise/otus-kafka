from kafka import KafkaProducer
import json, time

time.sleep(25)

producer = KafkaProducer(
    bootstrap_servers='kafka:9092',
    value_serializer=lambda v: json.dumps(v).encode('utf-8'),
    transactional_id="producer-1"
)

producer.init_transactions()

producer.begin_transaction()
for i in range(5):
    producer.send("topic1", {"msg": f"message {i} to topic1"})
    producer.send("topic2", {"msg": f"message {i} to topic2"})
producer.commit_transaction()
print("Transaction 1 committed")

producer.begin_transaction()
for i in range(2):
    producer.send("topic1", {"msg": f"message {i} to topic1 (will abort)"})
    producer.send("topic2", {"msg": f"message {i} to topic2 (will abort)"})
producer.abort_transaction()
print("Transaction 2 aborted")
