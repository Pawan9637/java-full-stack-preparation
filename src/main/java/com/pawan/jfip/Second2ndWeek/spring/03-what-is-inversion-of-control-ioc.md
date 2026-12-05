

---------------------------------------------------------------------------------------------
03) What is Inversion of Control (IOC) ?
---------------------------------------------------------------------------------------------

-> IOC stands for Inversion of Control

-> In normal Java application, the programmer is responsible for creating objects and managing dependencies among classes

		Ex:: 
			BillCollector bc = new BillCollector();
			bc.setPayment(new CreditCardPayment());

-> Here, the "control" of creating objects and injecting dependencies is with the programmer

-> If we use Spring Framework, this control is taken away from the programmer and given to the Spring Container

-> This shifting of control (object creation & dependency management) from programmer to container is called "Inversion of Control"

=> So IOC is a principle/concept which says:

		"Don't create objects and manage dependencies yourself, let the container do it for you"

Note: IOC Container is the one which implements this IOC principle in Spring

-> In Spring, IOC Container internally performs Dependency Injection (DI)

Interview Answer (Short):
"Inversion of Control is a principle where the responsibility of creating objects and managing their dependencies is shifted from the programmer to a container. In Spring, the IOC Container takes this responsibility and performs Dependency Injection on our behalf."