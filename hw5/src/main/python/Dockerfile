FROM python:3.11-slim

WORKDIR /app

COPY src/main/python/requirements.txt .

RUN pip install --no-cache-dir -r requirements.txt

COPY src/main/python/producer.py .

ENV PYTHONPATH=/app

CMD ["python", "-u", "producer.py"]
