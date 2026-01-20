docker exec -it kafka bash -c '
kafka-topics.sh \
  --create \
  --bootstrap-server kafka:9092 \
  --command-config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=admin password=admin user_admin=admin;") \
  --topic test \
  --partitions 1 \
  --replication-factor 1
'

docker exec -it kafka bash -c '
kafka-acls.sh \
  --bootstrap-server kafka:9092 \
  --command-config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=admin password=admin user_admin=admin;") \
  --add --allow-principal User:alice --operation Write --topic test
'

docker exec -it kafka bash -c '
kafka-acls.sh \
  --bootstrap-server kafka:9092 \
  --command-config <(echo -e "security.protocol=SASL_PLAINTEXT\nsasl.mechanism=PLAIN\nsasl.jaas.config=org.apache.kafka.common.security.plain.PlainLoginModule required username=admin password=admin user_admin=admin;") \
  --add --allow-principal User:bob --operation Read --topic test
'
