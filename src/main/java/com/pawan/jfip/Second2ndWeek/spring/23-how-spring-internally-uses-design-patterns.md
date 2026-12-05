# How Spring internally uses Design Patterns

---------------------------------------------------------------------------------------------
23) How Spring internally uses Design Patterns ?
---------------------------------------------------------------------------------------------

-> Spring Framework is built on top of several well known Design Patterns. Some important ones:

1) Singleton Pattern

		-> By default, Spring beans are created with "singleton" scope
		-> Only one object is created per IOC container and shared everywhere

2) Factory Pattern

		-> BeanFactory and ApplicationContext act as Factory - they are responsible for creating bean objects
		-> getBean() method internally uses Factory Pattern to return the requested bean

3) Proxy Pattern

		-> Used to implement AOP features like @Transactional, @Async, @Cacheable, Security

4) Strategy Pattern

		-> Spring Core suggests developing classes (using interfaces + multiple implementations) following Strategy Pattern
		-> This allows IOC container to inject the correct implementation at runtime

		Ex:: IPayment (interface) -> CreditCardPayment, DebitCardPayment, UpiPayment (implementations)

5) Template Method Pattern

		-> Used in classes like JdbcTemplate, RestTemplate, JmsTemplate
		-> Spring defines the common steps (template), and we just provide the specific logic (callback)

6) Front Controller Pattern

		-> Used in Spring Web MVC
		-> DispatcherServlet acts as Front Controller - it receives all incoming requests and routes them to appropriate Controllers

7) Dependency Injection Pattern (a form of IOC)

		-> Core to entire Spring Framework

Note: Knowing these design patterns helps us understand WHY Spring works the way it does internally

Interview Answer (Short):
"Spring Framework internally uses several design patterns - Singleton Pattern for default bean scope, Factory Pattern in BeanFactory/ApplicationContext for bean creation, Proxy Pattern for AOP features like @Transactional, Strategy Pattern for dependency injection of interface implementations, Template Method Pattern in JdbcTemplate/RestTemplate, and Front Controller Pattern in DispatcherServlet for Spring MVC."
