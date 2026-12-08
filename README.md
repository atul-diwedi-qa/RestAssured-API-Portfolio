# RestAssured API Automation Framework

A modular, scalable REST API test automation framework built using **Java**, **RestAssured**, **TestNG**, **Maven**, and **Log4j2**.

## Framework Architecture

* **base/** — BaseTest setup, URI initialization & per-class Log4j2 stream logging
* **builders/** — Reusable RequestSpecification builders (unauthenticated & token-authenticated)
* **config/** — Centralized environment & credential configuration
* **endpoints/** — API route constants
* **payloads/** — Dynamic request payload factories
* **tests/** — End-to-end chained CRUD & negative test suites
* **utils/** — HTTP method wrappers (GET, POST, PUT, PATCH, DELETE)
* **validators/** — Reusable status code & JSONPath assertion helpers
* **resources/log4j2.xml** — Structured execution logging configuration

## Key Features
* **Dynamic Token Chaining:** Automatically generates and injects authentication tokens across `PUT`, `PATCH`, and `DELETE` requests without hardcoded credentials.
* **Separation of Concerns:** Decouples endpoints, payload construction, request specifications, HTTP execution, and response assertions.
* **Per-Class Timestamped Logging:** Captures complete HTTP request and response logs per test execution class using Log4j2 `ThreadContext`.
* **Positive & Negative Coverage:** Covers full CRUD lifecycle (`POST` -> `GET` -> `PUT` -> `PATCH` -> `DELETE`), health checks, and invalid credential handling.

## How to Run Locally

    git clone https://github.com/atul-diwedi-qa/RestAssured-API-Portfolio.git
    cd RestAssured-API-Portfolio
    mvn clean test
