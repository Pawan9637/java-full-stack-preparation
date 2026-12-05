---------------------------------------------------------------------------------------------
19) What is Spring Boot Actuator ?
---------------------------------------------------------------------------------------------

-> Spring Boot Actuator is a sub-project of Spring Boot which provides Production-Ready features to monitor and manage our application

-> We add Actuator using starter dependency:

		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-actuator</artifactId>
		</dependency>

-> Once added, Actuator exposes several built-in endpoints (via HTTP or JMX) which give insights about the running application

Important Actuator Endpoints:

		1) /actuator/health      -> shows health status of application (UP/DOWN) and its dependencies (DB, disk space etc)
		2) /actuator/info        -> shows custom application info (configured in properties)
		3) /actuator/metrics     -> shows various metrics (memory usage, CPU usage, HTTP request counts etc)
		4) /actuator/env         -> shows all environment properties
		5) /actuator/beans       -> shows all Spring Beans loaded in application context
		6) /actuator/mappings    -> shows all the REST endpoint mappings
		7) /actuator/loggers     -> view and change logging levels at runtime

-> By default, only /health and /info are exposed. To expose all/other endpoints:

		management.endpoints.web.exposure.include=*

Note: In Production, we should NOT expose sensitive Actuator endpoints (like /env, /beans) publicly without securing them, as they reveal internal application details

Interview Answer (Short):
"Spring Boot Actuator is a sub-project that provides production-ready monitoring features through built-in HTTP endpoints like /actuator/health, /actuator/metrics, and /actuator/info, which give us insights into the application's health, performance metrics, and environment details - very useful for monitoring applications in production without writing any custom code."
