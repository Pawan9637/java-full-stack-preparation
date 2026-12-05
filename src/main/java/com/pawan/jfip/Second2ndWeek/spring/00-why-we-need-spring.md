

---------------------------------------------------------------------------------------------
00) Why we need Spring ?
---------------------------------------------------------------------------------------------

-> Before Spring, developers used to write Java EE applications using Servlets, JSP, EJB etc

-> In those applications, developers had to write code to create objects and manage dependencies among classes manually

-> This made classes tightly coupled

-> Tightly coupled classes are very difficult to maintain, test and extend

-> Also, in Java EE we had to depend heavily on specific interfaces/classes (Servlet API, EJB API etc), which made our code "invasive"

-> To overcome these problems, Spring Framework was introduced

=> Spring Framework gives us:

	1) Loose Coupling between classes (using IOC & DI)
	2) Lightweight, Non-Invasive framework (POJO based development)
	3) Built-in support for Transaction Management, Security, ORM, REST, Cloud etc
	4) Easy Unit Testing (because classes are loosely coupled)
	5) Faster development with less boilerplate code

Note: Without Spring, we end up writing a lot of plumbing code (object creation, dependency management, transaction handling) again and again. Spring takes care of all this for us.

Interview Answer (Short):
"We need Spring because it reduces tight coupling between classes using IOC and Dependency Injection, removes boilerplate code, supports POJO based development, and provides ready-made modules for transaction management, security, ORM, REST and Cloud - which makes application development faster, cleaner and easily testable."
