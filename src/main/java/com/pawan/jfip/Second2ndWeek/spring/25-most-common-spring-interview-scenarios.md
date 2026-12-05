# Most Common Spring Interview Scenarios

---------------------------------------------------------------------------------------------
25) Most Common Spring Interview Scenarios
---------------------------------------------------------------------------------------------

Scenario 1: "What happens if there are 2 beans of same type and you use @Autowired ?"

	-> We get "NoUniqueBeanDefinitionException" (ambiguity problem)
	-> Solution: Use @Qualifier annotation to specify which bean to inject, or use @Primary on one of the beans

Scenario 2: "What happens if @Autowired bean is not found ?"

	-> We get "NoSuchBeanDefinitionException"
	-> Solution: Either configure the required bean, or make @Autowired optional using "required = false"

		@Autowired(required = false)
		private IPayment payment;

Scenario 3: "Difference between @Component and @Bean ?"

	-> @Component is a class level annotation, used for component scanning (Spring detects and creates bean automatically)
	-> @Bean is a method level annotation, used inside @Configuration classes, where WE write the logic to create and return the object manually
	-> @Bean is generally used when we want to configure beans for classes from external libraries (which we cannot annotate with @Component)

Scenario 4: "Can we change scope of a bean from singleton to prototype at runtime ?"

	-> No, scope is defined at configuration time (XML/annotation), not at runtime

Scenario 5: "If @Transactional method calls another method internally (self-invocation) in the same class, will transaction apply ?"

	-> No, because Spring AOP uses Proxy, and the proxy is bypassed in self-invocation (the internal call doesn't go through proxy)
	-> Solution: Move the method to another bean and call it, or use AopContext.currentProxy() (not recommended), or use self-injection

Scenario 6: "What is circular dependency in Spring and how to resolve it ?"

	-> When Bean A depends on Bean B, and Bean B depends on Bean A -> Circular Dependency
	-> Spring throws "BeanCurrentlyInCreationException"
	-> Solution: Use Setter Injection instead of Constructor Injection for one of the beans, or use @Lazy annotation, or redesign to remove circular dependency

Scenario 7: "Why is constructor injection recommended over field injection ?"

	-> Constructor Injection makes dependencies mandatory and final (immutable) -> object cannot exist in incomplete state
	-> Easy to write Unit Tests (we can pass mock dependencies directly via constructor)
	-> Avoids circular dependency issues at compile time (fails fast)
	-> Field Injection requires reflection and makes class dependent on Spring container for testing

Interview Answer (Short for Scenario based questions):
"Common Spring interview scenarios revolve around handling ambiguity with multiple beans of same type (resolved using @Qualifier/@Primary), missing bean errors (NoSuchBeanDefinitionException), difference between @Component (class-level, auto-detected) and @Bean (method-level, manually configured), why self-invocation breaks @Transactional (due to proxy bypass), how to resolve circular dependencies (using setter injection or @Lazy), and why constructor injection is preferred over field injection (immutability, easy testing, fail-fast)."
