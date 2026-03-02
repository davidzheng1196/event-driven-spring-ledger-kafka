## Event-Driven Ledger

A production-style backend service built with Spring Boot 3, AOP, and Apache Kafka, designed to demonstrate clean architecture principles, cross-cutting concerns, and event-driven system design.

This project showcases how to structure a modern backend service with:

RESTful APIs

Cross-cutting concerns using AOP (timing, auditing)

Correlation ID propagation for observability

Asynchronous messaging with Kafka

Clean service-layer separation

Scalable event-driven design patterns

### Architecture Highlights

Spring Boot 3 (Java 17)

AOP for timing and audit logging

MDC-based Correlation ID for request tracing

Kafka Producer & Consumer

Clean layered structure (Controller → Service → Infrastructure)

Designed to evolve toward:

Transactional outbox pattern

Idempotent consumers

Event replay and resilience patterns

 ### Purpose

This project was built to explore:

Proxy-based AOP in Spring

Event-driven microservice communication

Observability patterns in distributed systems

Decoupling via asynchronous messaging

Backend interview-level system design concepts
