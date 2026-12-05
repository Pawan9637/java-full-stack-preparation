
---------------------------------------------------------------------------------------------
04) What is Dependency Injection (DI) ?
---------------------------------------------------------------------------------------------

-> Dependency Injection is a design pattern which is used to implement IOC

-> The process of injecting one class object into another class object is called Dependency Injection

-> Instead of a class creating its own dependent objects, the dependent objects are "injected" into it from outside (by the container)

Ex::

	Without DI:

		public class BillCollector {
			private IPayment payment = new CreditCardPayment(); //tightly coupled
		}

	With DI:

		public class BillCollector {
			private IPayment payment; //object will be injected by Spring

			public void setPayment(IPayment payment) {
				this.payment = payment;
			}
		}

-> Here, BillCollector is depending on IPayment, and that dependent object (CreditCardPayment / DebitCardPayment / UpiPayment) will be injected by Spring IOC Container

Note: DI makes our classes loosely coupled because the class is no longer responsible for creating its dependent objects

-> In Spring, IOC Container is responsible to perform Dependency Injection

Interview Answer (Short):
"Dependency Injection is a design pattern where the dependent objects required by a class are injected from outside by the container, instead of the class creating 
them on its own. This makes our classes loosely coupled. In Spring, the IOC Container is responsible for performing Dependency Injection."

