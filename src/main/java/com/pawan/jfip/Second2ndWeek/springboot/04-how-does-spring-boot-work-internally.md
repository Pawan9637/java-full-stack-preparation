---------------------------------------------------------------------------------------------
04) How does Spring Boot work internally ?
---------------------------------------------------------------------------------------------

-> Every Spring Boot application has a main class annotated with @SpringBootApplication

Ex::

	@SpringBootApplication
	public class MyApplication {

		public static void main(String[] args) {
			SpringApplication.run(MyApplication.class, args);
		}
	}

-> @SpringBootApplication is a combination of 3 annotations:

		1) @Configuration       -> marks class as a source of bean definitions
		2) @EnableAutoConfiguration -> enables Spring Boot's auto configuration mechanism
		3) @ComponentScan       -> scans current package and sub-packages for components

-> When we call SpringApplication.run(), internally Spring Boot does the following:

		1) Creates the ApplicationContext (IOC Container)
		2) Registers all the necessary Beans (using Component Scanning)
		3) Triggers Auto Configuration - checks classpath and configures beans accordingly
		4) Starts the Embedded Server (Tomcat by default) if it's a web application
		5) Application is up and running, ready to handle requests

Note: SpringApplication.run() is the entry point which bootstraps the entire Spring Boot application

Interview Answer (Short):
"When we run a Spring Boot application, the main() method calls SpringApplication.run(), which internally creates the ApplicationContext, scans and registers all the beans using Component Scanning, triggers Auto Configuration based on classpath dependencies, and starts the Embedded Server - all of this is driven by the @SpringBootApplication annotation which combines @Configuration, @EnableAutoConfiguration and @ComponentScan."
