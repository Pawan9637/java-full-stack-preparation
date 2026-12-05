# What is Loose Coupling in Spring

---------------------------------------------------------------------------------------------
16) What is Loose Coupling in Spring ?
---------------------------------------------------------------------------------------------

-> Coupling means the degree of dependency between two classes

-> Tight Coupling: When a class directly creates the object of another class using "new" keyword

		Ex::
			public class BillCollector {
				private IPayment payment = new CreditCardPayment(); //tightly coupled
			}

		-> If we want to change CreditCardPayment to UpiPayment, we need to modify BillCollector class (code change required)

-> Loose Coupling: When a class depends on an Interface/Abstraction, and the actual implementation object is injected from outside (by Spring)

		Ex::
			public class BillCollector {
				private IPayment payment; //loosely coupled, injected by Spring

				public void setPayment(IPayment payment) {
					this.payment = payment;
				}
			}

		-> If we want to change implementation from CreditCardPayment to UpiPayment, we just change the configuration, no code change required in BillCollector

Note: Loose Coupling makes our application flexible, maintainable and easily testable

Interview Answer (Short):
"Loose Coupling means a class depends on an abstraction (interface) rather than a concrete implementation, and the actual implementation object is injected from outside. This way, changing the implementation doesn't require any code changes in the dependent class, only configuration changes - making the application flexible and easily testable."
