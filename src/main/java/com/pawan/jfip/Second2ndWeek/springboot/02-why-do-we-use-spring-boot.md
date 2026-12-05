---------------------------------------------------------------------------------------------
02) Why do we use Spring Boot ?
---------------------------------------------------------------------------------------------

-> In plain Spring Framework, developers had to do a lot of manual configuration:

		1) Configure DispatcherServlet manually
		2) Configure Beans manually (XML or Java Config)
		3) Add and manage multiple dependencies & their compatible versions manually
		4) Setup external server (Tomcat) to deploy application
		5) Write boilerplate code for common configurations

-> All this manual setup is time consuming and error-prone (version conflicts between dependencies)

=> To overcome this, Spring Boot was introduced

-> We use Spring Boot because of:

1) Auto Configuration

		-> Spring Boot automatically configures beans based on dependencies present in classpath

2) Starter Dependencies

		-> Pre-defined set of dependencies bundled together with compatible versions (no version conflict issues)

3) Embedded Server Support

		-> No need to install/configure external Tomcat, Spring Boot has embedded Tomcat/Jetty/Undertow

4) Production Ready Features

		-> Spring Boot Actuator gives health checks, metrics, monitoring endpoints out of the box

5) Rapid Development

		-> We can build and run a Spring application within minutes

6) No XML Configuration

		-> Everything is Java based / Annotation based / Property based

Interview Answer (Short):
"We use Spring Boot because it drastically reduces manual configuration through Auto Configuration and Starter Dependencies, comes with Embedded Servers so we don't need to set up external Tomcat, and provides production-ready features like Actuator for monitoring - all of which allow rapid application development."
