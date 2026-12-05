---------------------------------------------------------------------------------------------
09) application.properties Vs application.yml
---------------------------------------------------------------------------------------------

-> Both application.properties and application.yml are used to externalize configuration in Spring Boot

-> Spring Boot automatically picks up configuration from these files located in src/main/resources

application.properties
	-> Key-Value pair format (flat structure)
	-> Uses "." (dot) for nested properties

	Ex::
		server.port=8080
		spring.datasource.url=jdbc:mysql://localhost:3306/mydb
		spring.datasource.username=root
		spring.datasource.password=root

application.yml (YAML)
	-> Hierarchical/Nested structure (uses indentation)
	-> More readable for complex/nested configurations
	-> Uses ":" (colon) and indentation instead of dots

	Ex::
		server:
		  port: 8080

		spring:
		  datasource:
		    url: jdbc:mysql://localhost:3306/mydb
		    username: root
		    password: root

Note: We should use either application.properties OR application.yml in a project, not both (if both exist, properties file takes priority by default)

-> YAML is generally preferred for complex configurations (like multiple profiles in single file) because of better readability, but functionally both achieve the same purpose

Interview Answer (Short):
"application.properties uses a flat key-value format with dot notation for nested properties, while application.yml uses a hierarchical/indented structure which is more readable especially for complex or nested configurations. Both serve the same purpose of externalizing configuration, and Spring Boot automatically loads whichever is present in src/main/resources."
