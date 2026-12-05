# Bean Life Cycle in Spring

---------------------------------------------------------------------------------------------
10) Bean Life Cycle in Spring
---------------------------------------------------------------------------------------------

-> Spring Bean life cycle goes through the following phases:

1) Instantiation
		-> IOC container creates the object of the bean (using constructor)

2) Populate Properties
		-> IOC container injects the dependencies (DI) into the bean

3) Pre-Initialization (BeanPostProcessor - before)
		-> postProcessBeforeInitialization() method will be called (if BeanPostProcessor is implemented)

4) Initialization
		-> If bean implements InitializingBean interface, afterPropertiesSet() method will be called
		-> If we have custom init-method configured, that method will be called

5) Post-Initialization (BeanPostProcessor - after)
		-> postProcessAfterInitialization() method will be called

6) Bean is Ready to Use
		-> Bean is now fully initialized and ready to be used by application

7) Destruction
		-> When container is closed/shutdown, if bean implements DisposableBean interface, destroy() method will be called
		-> If we have custom destroy-method configured, that method will be called

Ex (Custom init & destroy methods)::

	<bean id="myBean" class="in.ashokit.MyClass" init-method="init" destroy-method="cleanup" />

Note: For Singleton beans, life cycle is managed completely by container (creation to destruction). For Prototype beans, container creates the object but doesn't manage destruction - that is the responsibility of the calling code

Interview Answer (Short):
"Spring Bean life cycle starts with instantiation, followed by dependency injection (populating properties), then initialization callbacks (BeanPostProcessor, InitializingBean, custom init-method), then the bean is ready to use, and finally destruction callbacks (DisposableBean, custom destroy-method) when the container is shut down."
