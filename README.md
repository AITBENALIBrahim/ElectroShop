# 🛒 ElectroShop - Advanced Spring Boot Architecture

An enterprise-grade backend application built with **Spring Boot 4.1.0** and **Java 25**, demonstrating modern software engineering practices, resilience patterns, and background processing.

This project serves as a laboratory for IoT sensors and microcontrollers, but more importantly, as a showcase of scalable backend architecture.

## 🚀 Architectural Highlights & Technologies

This project goes beyond basic CRUD operations to implement real-world enterprise patterns:

*   **Virtual Threads (Project Loom):** Configured to handle high-concurrency web requests efficiently without blocking OS threads.
*   **Aspect-Oriented Programming (AOP):** Custom aspect (`PerformanceMonitorAspect`) to intercept method executions (`@Around`), log precise execution times, and monitor system bottlenecks without polluting the business logic.
*   **Decoupling with Spring Events:** Utilized `@TransactionalEventListener` and `@Async` to decouple the main checkout transaction from secondary operations (like PDF invoice generation and email sending), ensuring fast API response times.
*   **Resilience & Fault Tolerance:** Implemented `Spring Retry` (`@Retryable` and `@Recover`) to handle external API failures (e.g., third-party shipping servers) gracefully with fallback strategies.
*   **Concurrency Protection:** Applied `@ConcurrencyLimit` to protect critical inventory endpoints from race conditions during simultaneous checkout requests.
*   **High-Performance Batch Processing:** Engineered a robust data ingestion pipeline using **Spring Batch** to parse supplier CSV files, apply wholesale business rules, and persist products in chunks to optimize memory and database I/O.
*   **Automated Background Maintenance:** Leveraged `Spring Scheduling` (`@Scheduled`) to execute self-maintenance tasks (e.g., cleaning abandoned shopping carts) safely in the background.
*   **Lifecycle Management & DI:** Mastered Spring's IoC container using `@Qualifier` for resolving multiple payment gateway implementations, and `@PostConstruct` / `@PreDestroy` for safe resource allocation and graceful shutdowns.
*   **Caching Strategy:** Integrated Spring Cache (`@Cacheable`) to minimize expensive database hits for frequently accessed product catalogs.

## 🛠️ Tech Stack

*   **Framework:** Spring Boot 4.1.0 (Web, Data JPA, Batch, AOP, Cache, Retry)
*   **Language:** Java 25
*   **Database:** H2 In-Memory Database
*   **Boilerplate Reduction:** Lombok

## 🚦 How to Run

1. Clone the repository.
2. Ensure you have JDK 25 installed.
3. Build the project using Maven:
   ```bash
   ./mvnw clean install
   ```
4. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
5. Simulate a purchase (and watch the AOP, Virtual Threads, and Resilience features in the terminal):
   `http://localhost:8081/api/buy?id=1&qty=2`

## 📊 Terminal Insights

When running the application, observe the console logs for detailed architectural behaviors:
- `[Batch Writer]` processing chunked data.
- `[Virtual Thread]` handling incoming requests.
- `[ShippingService]` attempting retries and executing `[Emergency Plan]` fallbacks.
- `[AOP Monitor]` tracking exact milliseconds spent during the transaction.