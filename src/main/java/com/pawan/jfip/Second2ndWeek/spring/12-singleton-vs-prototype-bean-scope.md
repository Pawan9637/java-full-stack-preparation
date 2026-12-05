# Singleton Vs Prototype Bean Scope

---------------------------------------------------------------------------------------------
12) Singleton Vs Prototype Bean Scope
---------------------------------------------------------------------------------------------

Singleton Scope
	-> Only one object will be created per IOC container
	-> Same object will be returned every time we call getBean()
	-> Object is created eagerly (when container starts)
	-> Default scope in Spring
	-> Used for Stateless beans (Service, DAO classes - no instance variables holding request specific data)

Prototype Scope
	-> A new object will be created every time we call getBean()
	-> Object is created lazily (only when requested)
	-> Not the default scope, we need to explicitly configure
	-> Used for Stateful beans (beans which hold some state/data specific to a particular request/operation)

Ex::

	<bean id="car" class="in.ashokit.Car" />  <!-- singleton by default -->

	<bean id="motor" class="in.ashokit.Motor" scope="prototype" />

Note: Container will create singleton bean objects when IOC starts itself. For prototype beans, object will be created only when context.getBean() is called, and every call returns a new object

Interview Answer (Short):
"Singleton scope creates only one object for a bean and that same object is shared everywhere, and it's the default scope in Spring - suitable for stateless beans. Prototype scope creates a new object every time the bean is requested - suitable for stateful beans. Singleton beans are created eagerly when container starts, while prototype beans are created lazily on each getBean() call."
