# Real-time Example of AOP

---------------------------------------------------------------------------------------------
19) Real-time Example of AOP
---------------------------------------------------------------------------------------------

-> Let's take a real-time scenario: Logging

-> In a project, we have multiple Service classes:

		UserService, OrderService, PaymentService

-> Requirement: Before and after every method execution, we need to log method name and execution time (for debugging/monitoring)

-> Without AOP: We would write logging code inside every method of every Service class (code duplication)

		public void saveUser(User user) {
			log.info("saveUser method started"); //cross cutting logic
			//business logic
			log.info("saveUser method ended"); //cross cutting logic
		}

-> With AOP: We write this logging logic ONCE in an Aspect class, and apply it to all Service methods using Pointcut expression

Ex::

	@Aspect
	@Component
	public class LoggingAspect {

		@Around("execution(* in.ashokit.service.*.*(..))")
		public Object logMethod(ProceedingJoinPoint pjp) throws Throwable {

			System.out.println("Method Started: " + pjp.getSignature());
			Object result = pjp.proceed(); //actual business method will execute here
			System.out.println("Method Ended: " + pjp.getSignature());

			return result;
		}
	}

-> Here, "execution(* in.ashokit.service.*.*(..))" is a Pointcut expression which says "apply this aspect to all methods of all classes inside in.ashokit.service package"

Other Real-time Use Cases of AOP:

	1) Logging
	2) Security (Authentication/Authorization checks)
	3) Transaction Management (@Transactional internally uses AOP)
	4) Exception Handling
	5) Performance Monitoring (method execution time)
	6) Auditing (who did what, when)

Interview Answer (Short):
"A real-time example of AOP is Logging - instead of writing logging code in every Service method, we write a single Aspect class with a Pointcut expression targeting all Service methods, and Spring AOP automatically applies that logging logic before/after those methods execute. Similarly, AOP is used in real-time for Security, Transaction Management, Exception Handling and Performance Monitoring."
