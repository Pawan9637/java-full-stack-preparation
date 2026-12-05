---------------------------------------------------------------------------------------------
07) What is Starter Dependency ?
---------------------------------------------------------------------------------------------

-> Starter Dependency is a pre-defined set/bundle of dependencies, grouped together for a specific purpose

-> Instead of adding individual dependencies one by one and worrying about their compatible versions, we just add ONE starter dependency, and Spring Boot will pull in all the required dependencies automatically

Ex::

	<dependency>
		<groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-web</artifactId>
	</dependency>

-> spring-boot-starter-web internally brings:

		Spring MVC, Embedded Tomcat, Jackson (JSON), Validation API etc

-> Some commonly used Starters:

		1) spring-boot-starter-web         -> for building web applications & REST APIs
		2) spring-boot-starter-data-jpa    -> for database operations using Spring Data JPA
		3) spring-boot-starter-security    -> for Authentication & Authorization
		4) spring-boot-starter-test        -> for writing unit/integration tests
		5) spring-boot-starter-actuator    -> for monitoring & production-ready features
		6) spring-boot-starter-validation  -> for bean validation

Note: All the dependencies pulled by a starter are version-compatible with each other (no manual version management needed)

Interview Answer (Short):
"A Starter Dependency is a pre-packaged bundle of multiple dependencies required for a specific functionality, with all compatible versions managed by Spring Boot. For example, spring-boot-starter-web brings in Spring MVC, Embedded Tomcat and Jackson together, so we don't need to add and manage each dependency and its version manually."
