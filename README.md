# FraudSight — AI-Powered Fraud/Anomaly Detection Platform

Polyglot microservices platform combining a Spring Boot transaction API with a
Python/FastAPI ML service for real-time anomaly scoring, LLM-generated
explanations, and semantic similarity search over flagged transactions.

## Status: In active development (Week 1 of 4)

## Architecture
- Java/Spring Boot — transaction ingestion, auth, admin API
- Python/FastAPI — anomaly detection model + LLM explanations
- Kafka — async event streaming between services
- PostgreSQL + pgvector — persistence + semantic search
- AWS — deployment target

More details coming as the project progresses.