
# Adaptive API Security Gateway

An adaptive security gateway designed to protect REST APIs through authentication, authorization, behavioral threat detection, risk-based decisions, and dynamic mitigation.

## Problem Statement

Traditional API security often relies on static authentication and rate-limiting rules. These controls may not adequately respond to suspicious behavior that develops across multiple requests.

This project aims to detect suspicious API usage patterns and apply explainable, risk-based security controls.

## Planned Architecture

- **API Gateway:** Spring Cloud Gateway
- **Backend:** Java 25, Spring Boot
- **Authentication:** Spring Security and JWT
- **Authorization:** Role-based and resource-ownership checks
- **Behavioral Detection:** Custom rule-based detection engine
- **Risk Management:** Explainable risk scoring
- **Temporary Mitigation:** Redis-based restrictions and rate limits
- **Database:** PostgreSQL
- **Dashboard:** React
- **Testing:** Postman and automated integration tests
- **Deployment:** Docker and AWS

## Core Features

1. Centralized API request routing.
2. JWT authentication and request validation.
3. Resource-level authorization.
4. Detection of credential stuffing and API enumeration patterns.
5. Explainable behavioral risk scoring.
6. Adaptive rate limiting and temporary restrictions.
7. Incident logging and security dashboard.
8. Auditable mitigation decisions with expiry and safeguards.

## Security Scenarios

- Repeated failed login attempts.
- Invalid or expired JWT tokens.
- Excessive API requests.
- Attempts to access another user's resources.
- Sequential resource-ID enumeration.

## Evaluation

The implementation will be evaluated using:

- Attack detection rate.
- False-positive rate.
- Detection latency.
- Mitigation latency.
- Request throughput and performance overhead.

## Project Status

Under development.

## Important Scope Boundary

The gateway provides centralized security controls, but application-level authorization must still be enforced by backend services. The gateway alone cannot guarantee protection against Broken Object Level Authorization (BOLA).
