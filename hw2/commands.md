# Выполненные команды

- ## Создание топика test
docker exec -it kafka bash -c '
kafka-topics.sh \
--create \
--bootstrap-server kafka:9092 \
--command-config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=admin password=admin user_admin=admin;") \
--topic test \
--partitions 1 \
--replication-factor 1
'
![create_topic.png](create_topic.png)

- ## Выдача alice прав на Write
docker exec -it kafka bash -c '
kafka-acls.sh \
--bootstrap-server kafka:9092 \
--command-config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=admin password=admin user_admin=admin;") \
--add --allow-principal User:alice --operation Write --operation test
'

![grant_write.png](grant_write.png)

- ## Выдача bob прав на Read
docker exec -it kafka bash -c '
kafka-acls.sh \
--bootstrap-server kafka:9092 \
--command-config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=admin password=admin user_admin=admin;") \
--add --allow-principal User:bob --operation Read --topic Describe --topic test
'

docker exec -it kafka bash -c '
kafka-acls.sh \
--bootstrap-server kafka:9092 \
--command-config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=admin password=admin user_admin=admin;") \
--add \
--allow-principal User:bob \
--operation Read \
--group "*"
'
![grant_read.png](grant_read.png)

- ## Получение списка топиков от имени alice
docker exec -it kafka bash -c '
kafka-topics.sh \
--list \
--bootstrap-server kafka:9092 \
--command-config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=alice password=alice user_alice=alice;") \
'
![alice_get_topics.png](alice_get_topics.png)

- ## Получение списка топиков от имени bob
docker exec -it kafka bash -c '
kafka-topics.sh \
--list \
--bootstrap-server kafka:9092 \
--command-config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=bob password=bob user_bob=bob;") \
'
![bob_get_topics.png](bob_get_topics.png)

- ## Получение списка топиков от имени charlie
docker exec -it kafka bash -c '
kafka-topics.sh \
--list \
--bootstrap-server kafka:9092 \
--command-config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=charlie password=charlie user_charlie=charlie;") \
'
![charlie_get_topics.png](charlie_get_topics.png)

- ## Отправка сообщения от имени alice
docker exec -it kafka bash -c '
echo "Hello" | kafka-console-producer.sh \
--bootstrap-server kafka:9092 \
--producer.config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=alice password=alice user_alice=alice;") \
--topic test
'
![alice_write.png](alice_write.png)

- ## Отправка сообщения от имени bob
docker exec -it kafka bash -c '
echo "Hello" | kafka-console-producer.sh \
--bootstrap-server kafka:9092 \
--producer.config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=bob password=bob user_bob=bob;") \
--topic test
'
![bob_write.png](bob_write.png)

- ## Отправка сообщения от имени charlie
docker exec -it kafka bash -c '
echo "Hello" | kafka-console-producer.sh \
--bootstrap-server kafka:9092 \
--producer.config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=charlie password=charlie user_charlie=charlie;") \
--topic test
'
![charlie_write.png](charlie_write.png)

- ## Получение сообщения от имени alice
docker exec -it kafka bash -c '
kafka-console-consumer.sh \
--bootstrap-server kafka:9092 \
--consumer.config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=alice password=alice user_alice=alice;") \
--topic test \
--from-beginning
'
![alice_read.png](alice_read.png)

- ## Получение сообщения от имени bob
docker exec -it kafka bash -c '
kafka-console-consumer.sh \
--bootstrap-server kafka:9092 \
--consumer.config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=bob password=bob user_bob=bob;") \
--topic test \
--from-beginning
'
![bob_read.png](bob_read.png)

- ## Получение сообщения от имени charlie
docker exec -it kafka bash -c '
kafka-console-consumer.sh \
--bootstrap-server kafka:9092 \
--consumer.config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=charlie password=charlie user_charlie=charlie;") \
--topic test \
--from-beginning
'
![charlie_read.png](charlie_read.png)
