---------------------------------------------------------------------------------------------
24) How did you use Spring Boot in your project ?
---------------------------------------------------------------------------------------------

-> This is an experience-based question, customize based on YOUR actual project

-> Sample Answer Structure:

"In my project, I used Spring Boot to build RESTful Microservices. I used spring-boot-starter-web to build REST APIs, spring-boot-starter-data-jpa with MySQL/PostgreSQL for persistence, and spring-boot-starter-security with JWT for authentication and authorization.

I followed Layered Architecture - Controller layer exposing REST endpoints using @RestController, Service layer with business logic and @Transactional for managing transactions, and Repository layer using Spring Data JPA for CRUD operations.

I used DTOs to separate API contracts from Entity classes, and used Bean Validation (@Valid, @NotBlank, @Email) to validate incoming request payloads.

For exception handling, I implemented Global Exception Handling using @RestControllerAdvice and @ExceptionHandler, returning consistent error responses across all APIs.

I used application-{profile}.properties files to manage configurations across Dev, QA and Production environments, activated using spring.profiles.active.

For monitoring, I integrated Spring Boot Actuator with Prometheus and Grafana to track application health and performance metrics.

In Microservices architecture, I used Spring Cloud - Eureka for Service Discovery, FeignClient for inter-service REST calls, and Spring Cloud Gateway as API Gateway for routing and load balancing."

Note: Replace this with YOUR actual modules, business logic, challenges faced, and how you solved them using Spring Boot features

Interview Answer (Short):
"In my project, I used Spring Boot to build REST APIs and Microservices following Layered Architecture, with Spring Data JPA for persistence, DTOs for clean API contracts, Bean Validation for request validation, Global Exception Handling using @RestControllerAdvice, Profiles for environment-specific configuration, and Actuator with Prometheus/Grafana for monitoring. I also used Spring Cloud components like Eureka and FeignClient for microservices communication."
