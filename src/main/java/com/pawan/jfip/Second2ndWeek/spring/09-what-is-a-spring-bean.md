# What is a Spring Bean

---------------------------------------------------------------------------------------------
09) What is a Spring Bean ?
---------------------------------------------------------------------------------------------

-> Any Java object which is created and managed by Spring IOC Container is called a Spring Bean

-> To make a class as Spring Bean, we can configure it in 2 ways:

		1) XML based configuration

			<bean id="billCollector" class="in.ashokit.BillCollector" />

		2) Annotation based configuration

			@Component
			public class BillCollector {

			}

-> Once a class is configured as Spring Bean, IOC Container will:

		1) Create object for that class
		2) Manage its life cycle
		3) Manage its scope
		4) Inject required dependencies into it

Note: A normal Java object becomes a "Spring Bean" only when it is managed by IOC Container. If we create object using "new" keyword directly, that is NOT a Spring Bean

Interview Answer (Short):
"A Spring Bean is a Java object whose creation, configuration, dependency injection and life cycle is managed by the Spring IOC Container. We can configure a class as a Spring Bean either using XML <bean> tag or using annotations like @Component, @Service, @Repository, @Controller."
