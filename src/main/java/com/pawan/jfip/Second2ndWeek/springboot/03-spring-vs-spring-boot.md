---------------------------------------------------------------------------------------------
03) Spring Vs Spring Boot
---------------------------------------------------------------------------------------------

Spring Framework
	-> Requires manual configuration (XML / Java Config) for Beans, DispatcherServlet etc
	-> Developer needs to manually add and manage compatible dependency versions
	-> Needs external server (Tomcat/Jetty) to be installed and configured separately
	-> No built-in production monitoring tools
	-> More boilerplate code, more setup time
	-> Flexible - full control over every configuration

Spring Boot
	-> Provides Auto Configuration - reduces manual bean configuration
	-> Provides Starter Dependencies - dependencies bundled with compatible versions
	-> Comes with Embedded Server (Tomcat by default) - no separate server setup
	-> Provides Spring Boot Actuator for production monitoring (health, metrics)
	-> Minimal boilerplate, faster setup, rapid development
	-> Opinionated defaults, but we can override if needed

Note: Spring Boot is built ON TOP of Spring Framework. Spring Boot internally uses Spring Core, Spring MVC, Spring Data etc. It is not a different framework, it is a tool that makes using Spring easier and faster

Interview Answer (Short):
"Spring Framework requires a lot of manual configuration for beans, dependencies and server setup, whereas Spring Boot is built on top of Spring and simplifies all of this using Auto Configuration, Starter Dependencies and Embedded Servers. Spring Boot is not a replacement for Spring, it is an extension that makes Spring development faster and easier."
