# What is Aspect Oriented Programming (AOP)

---------------------------------------------------------------------------------------------
18) What is Aspect Oriented Programming (AOP) ?
---------------------------------------------------------------------------------------------

-> In any application:

		Application = Business Logic + Cross Cutting Logic

-> Business Logic: The core logic specific to the application (Ex: calculating bill amount, saving user details)

-> Cross Cutting Logic: Common logic which is required across multiple modules/classes of the application

		Ex: Logging, Security, Transaction Management, Auditing, Exception Handling

-> If we write Cross Cutting Logic inside every business method, code becomes:

		1) Duplicated across many classes
		2) Difficult to maintain
		3) Business logic gets mixed with cross cutting logic (reduces readability)

=> AOP stands for Aspect Oriented Programming

-> AOP is a programming paradigm which allows us to separate Cross Cutting Logic from Business Logic

-> Spring AOP module is used to implement Cross Cutting concerns separately as "Aspects" and apply them to business methods without modifying the business logic code

Important AOP Terminologies:

1) Aspect      -> The cross cutting logic module (Ex: LoggingAspect)
2) Advice      -> The actual action taken (Ex: @Before, @After, @Around)
3) Join Point  -> A point during execution of program (Ex: method call) where aspect can be applied
4) Pointcut    -> Expression that matches join points (which methods aspect should apply to)
5) Weaving     -> The process of linking aspects with target objects

Note: Spring AOP uses Proxy Pattern internally to implement AOP

Interview Answer (Short):
"AOP stands for Aspect Oriented Programming. It is a programming paradigm that helps us separate Cross Cutting Logic (like logging, security, transaction management) from Business Logic. Instead of writing this common logic inside every business method, we write it once as an 'Aspect' and apply it to required methods using Pointcuts and Advices, without modifying the actual business logic code."
