---------------------------------------------------------------------------------------------
25) Most Common Spring Boot Production Issues
---------------------------------------------------------------------------------------------

Issue 1: Application failing to start due to "Port already in use"

	-> Cause: Another process is already using the configured port (default 8080)
	-> Solution: Change port using server.port property, or kill the process using that port

Issue 2: "Bean creation exception" / Circular Dependency

	-> Cause: Two beans depending on each other
	-> Solution: Use Setter Injection instead of Constructor Injection, or @Lazy annotation, or redesign

Issue 3: OutOfMemoryError in Production

	-> Cause: Memory leaks, large dataset processing without pagination, unclosed resources (connections, streams)
	-> Solution: Use Pagination, proper connection pool configuration (HikariCP), monitor heap usage with Actuator/APM tools, increase JVM heap size if genuinely needed

Issue 4: Slow API Response Time

	-> Cause: N+1 query problem in JPA (lazy loading issue), missing database indexes, no caching
	-> Solution: Use JOIN FETCH or @EntityGraph to avoid N+1 problem, add proper indexes, implement caching using @Cacheable

Issue 5: Connection Pool Exhausted

	-> Cause: DB connections not being released properly, too many concurrent requests, pool size too small
	-> Solution: Properly configure HikariCP pool size (spring.datasource.hikari.maximum-pool-size), ensure transactions are not held longer than required

Issue 6: Application crashing due to Unhandled Exceptions

	-> Cause: No Global Exception Handling implemented
	-> Solution: Implement @RestControllerAdvice with proper @ExceptionHandler methods for all expected exceptions

Issue 7: Configuration not picked up correctly in different environments

	-> Cause: Wrong profile activated, or property file naming mismatch
	-> Solution: Verify spring.profiles.active value, verify application-{profile}.properties naming convention

Issue 8: Microservices - One service down causing cascading failure

	-> Cause: No fault tolerance mechanism in place
	-> Solution: Implement Circuit Breaker pattern using Resilience4j / Spring Cloud Circuit Breaker, fallback methods

Issue 9: CORS Issues in Production

	-> Cause: Frontend (different domain/port) blocked by browser due to missing CORS configuration
	-> Solution: Configure CORS properly using @CrossOrigin or global CorsConfiguration, allow only required origins (not "*" in production for security)

Issue 10: Sensitive data exposed via Actuator endpoints

	-> Cause: All actuator endpoints exposed publicly without security
	-> Solution: Secure actuator endpoints using Spring Security, expose only necessary endpoints (health, info) externally

Interview Answer (Short):
"Common Spring Boot production issues include port conflicts on startup, circular dependency bean creation errors, OutOfMemoryError due to unbounded data fetching or connection leaks, slow APIs caused by N+1 query problems or missing indexes, connection pool exhaustion due to improper Hikari configuration, unhandled exceptions crashing the app without Global Exception Handling, wrong profile activation causing configuration mismatches, cascading failures in microservices without Circuit Breakers, CORS issues with frontend integration, and security risks from exposing all Actuator endpoints publicly without proper access control."
