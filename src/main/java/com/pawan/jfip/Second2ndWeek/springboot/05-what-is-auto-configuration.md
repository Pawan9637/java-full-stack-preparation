---------------------------------------------------------------------------------------------
05) What is Auto Configuration ?
---------------------------------------------------------------------------------------------

-> Auto Configuration is the core feature of Spring Boot

-> It means Spring Boot automatically configures the Beans required for our application based on:

		1) Dependencies (jars) present in the classpath
		2) Properties defined in application.properties / application.yml

Ex::

	-> If "spring-boot-starter-web" dependency is present in classpath, Spring Boot will automatically configure:

			DispatcherServlet, Embedded Tomcat, Jackson (for JSON conversion) etc

	-> If "spring-boot-starter-data-jpa" dependency is present, Spring Boot will automatically configure:

			DataSource, EntityManagerFactory, TransactionManager etc

Note: Without Auto Configuration, we would have to manually configure all these beans ourselves (like we used to do in plain Spring)

-> Auto Configuration is enabled using @EnableAutoConfiguration annotation (which is part of @SpringBootApplication)

Interview Answer (Short):
"Auto Configuration is Spring Boot's feature of automatically configuring beans required for our application, based on the dependencies (jars) available in classpath and properties defined in application.properties/yml. For example, if spring-boot-starter-web is present, Spring Boot auto-configures DispatcherServlet and Embedded Tomcat - we don't have to configure them manually."
