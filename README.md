# Claim Validator Microservice

This project is a modular, AI-augmented claim validation engine built with Spring Boot. It provides a backend microservice to validate batches of healthcare claims using a configurable set of business rules and suggests corrections for invalid claims using a mock AI service.

## Design Decisions

- **Modular Rule Engine**: The validation logic is built around a `ValidationRule` interface. Each business rule is an independent, autowired component. This makes the system highly extensible—new rules can be added without modifying existing logic.
- **SOLID Principles**: The design adheres to SOLID principles, particularly the Single Responsibility Principle (each class has a specific purpose) and the Open/Closed Principle (the system is open for extension but closed for modification).
- **Dependency Injection**: Spring's dependency injection is used to manage components like services and rules, promoting loose coupling and testability.
- **Mockable AI Service**: The AI suggestion logic is abstracted behind an `AIService` interface. A `MockAIService` is provided for development and testing, allowing for a seamless transition to a real AI provider (e.g., Azure OpenAI) in the future.
- **Configurable Rules**: Each validation rule can be enabled or disabled via the `application.properties` file, providing operational flexibility without requiring a code change or redeployment.

## How to Run the Application

1.  **Prerequisites**:
    - Java 17 or later
    - Maven 3.6 or later

2.  **Build the project**:
    ```bash
    mvn clean install
    ```

3.  **Run the application**:
    ```bash
    mvn spring-boot:run
    ```
    The service will start on `http://localhost:8080`.

## How to Test the Application

- **Run all tests**:
  ```bash
  mvn test
  ```

- **API Endpoint**: `POST /api/v1/claims/validate`

- **Example `curl` command**:
  ```bash
  curl -X POST http://localhost:8080/api/v1/claims/validate \
  -H "Content-Type: application/json" \
  -d '[
    {
      "claim_id": "CLM-001",
      "member_id": "MBR-123",
      "provider_id": "PRV-001",
      "submission_date": "2025-09-15",
      "service_date": "2025-09-16",
      "diagnosis_codes": ["R51"],
      "procedure_codes": ["99214"]
    },
    {
      "claim_id": "CLM-002",
      "member_id": "MBR-456",
      "provider_id": "PRV-002",
      "submission_date": "2025-09-20",
      "service_date": "2025-09-18",
      "diagnosis_codes": ["J06.9"],
      "procedure_codes": ["99214"]
    }
  ]'
  ```

## Key Assumptions and Tradeoffs

- **In-Memory Data**: The service uses in-memory mock data for provider lists and CPT-DX code compatibility. In a production environment, this would be replaced with a database or a dedicated microservice.
- **Synchronous AI Suggestions**: The AI suggestion is currently a synchronous call. For a high-volume system with a real LLM, this might introduce latency. An asynchronous approach (e.g., using a message queue) could be considered for better performance.
- **No Authentication/Authorization**: The API is currently unsecured. In a real-world scenario, endpoints would be protected using a mechanism like OAuth2 or JWT.
