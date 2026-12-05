# How Spring achieves Loose Coupling

---------------------------------------------------------------------------------------------
17) How Spring achieves Loose Coupling ?
---------------------------------------------------------------------------------------------

-> Spring achieves Loose Coupling using the following concepts:

1) IOC (Inversion of Control)

		-> Object creation responsibility is moved from programmer to Spring Container

2) Dependency Injection (DI)

		-> Dependent objects are injected into target objects by container, instead of target class creating them

3) Programming to Interfaces

		-> Classes depend on Interfaces (IPayment) instead of concrete classes (CreditCardPayment)

		Ex::
			@Component
			public class BillCollector {

				@Autowired
				private IPayment payment; //depends on interface
			}

4) Strategy Design Pattern

		-> Spring Core suggests following Strategy Design Pattern (favour composition over inheritance, code to interfaces, open for extension/closed for modification) so that dependencies can be easily managed and swapped

5) Autowiring

		-> Spring automatically identifies and injects the correct implementation, we don't hardcode object creation anywhere

Note: Because of all these, if tomorrow we want to change CreditCardPayment to UpiPayment, we just change the bean configuration (XML/annotation), no Java code change is required in BillCollector class

Interview Answer (Short):
"Spring achieves Loose Coupling through IOC and Dependency Injection - by making classes depend on interfaces instead of concrete implementations, and injecting the actual implementation objects through the container using Autowiring. This follows the Strategy Design Pattern principles, so implementations can be swapped just by changing configuration, without modifying the dependent class."
