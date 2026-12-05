---------------------------------------------------------------------------------------------
10) How do you manage Environment Specific Configurations ?
---------------------------------------------------------------------------------------------

-> In real-time projects, we have multiple environments:

		Dev, QA/Test, Staging, Production

-> Each environment needs different configuration values (different DB URL, different server port, different logging level etc)

-> Spring Boot allows us to manage this using "Profiles"

-> We create separate properties file for each environment:

		application-dev.properties
		application-qa.properties
		application-prod.properties

Ex (application-dev.properties)::

		spring.datasource.url=jdbc:mysql://localhost:3306/devdb

Ex (application-prod.properties)::

		spring.datasource.url=jdbc:mysql://prodserver:3306/proddb

-> We activate a specific profile using:

		1) In application.properties:

				spring.profiles.active=dev

		2) Or while running the application (command line):

				java -jar myapp.jar --spring.profiles.active=prod

		3) Or as environment variable:

				SPRING_PROFILES_ACTIVE=prod

Note: Common properties (which don't change across environments) are kept in application.properties, and environment-specific properties are kept in application-{profile}.properties. Profile-specific properties will OVERRIDE the common ones

Interview Answer (Short):
"We manage environment specific configurations using Spring Boot Profiles - by creating separate property files like application-dev.properties, application-qa.properties, application-prod.properties, and activating the required profile using spring.profiles.active property, either in the properties file itself, as a command-line argument, or as an environment variable."
