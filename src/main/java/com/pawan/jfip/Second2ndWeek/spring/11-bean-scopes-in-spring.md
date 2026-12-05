# Bean Scopes in Spring

---------------------------------------------------------------------------------------------
11) Bean Scopes in Spring
---------------------------------------------------------------------------------------------

-> Bean scope decides how many objects should be created for a Spring Bean

-> Spring supports the following scopes:

1) singleton (Default Scope)

		-> Only ONE object will be created for the bean per IOC container
		-> This single object will be shared whenever the bean is requested
		-> Object is created when IOC container starts (eager initialization)

2) prototype

		-> A NEW object will be created every time the bean is requested using getBean()

3) request

		-> A new object will be created for each HTTP Request
		-> Applicable only in Web Applications

4) session

		-> A new object will be created for each HTTP Session
		-> Applicable only in Web Applications

Ex::

	<bean id="motor" class="in.ashokit.Motor" scope="prototype" />

	<bean id="car" class="in.ashokit.Car" /> <!-- default singleton -->

Note: To save memory, Spring made the default scope as "singleton"

Interview Answer (Short):
"Bean scope decides how many instances of a bean will be created by the IOC container. Spring provides singleton (one object, default), prototype (new object every time), request and session scopes (used in web applications, scoped to HTTP request/session respectively)."
