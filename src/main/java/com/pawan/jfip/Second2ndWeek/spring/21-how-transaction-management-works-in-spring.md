# How Transaction Management works in Spring

---------------------------------------------------------------------------------------------
21) How Transaction Management works in Spring ?
---------------------------------------------------------------------------------------------

-> Spring Transaction Management internally works using AOP and Proxy Pattern

-> When we annotate a method with @Transactional, Spring creates a Proxy object for that bean

-> Whenever that method is called, the call first goes to the Proxy object (not directly to actual object)

-> Proxy object will:

		1) Start a new Transaction (before calling actual method)
		2) Call the actual business method
		3) If method executes successfully -> Proxy will COMMIT the transaction
		4) If method throws an Exception -> Proxy will ROLLBACK the transaction

Ex::

	@Service
	public class AccountServiceImpl implements AccountService {

		@Transactional
		public void transferAmount(String fromAcc, String toAcc, double amount) {
			debitAmount(fromAcc, amount);
			creditAmount(toAcc, amount);
		}
	}

Flow::

	Client --> Proxy(AccountServiceImpl) --> begin transaction
									  --> AccountServiceImpl.transferAmount() [actual method]
									  --> if success --> commit
									  --> if exception --> rollback

Note: By default, @Transactional rolls back only for RuntimeExceptions (Unchecked Exceptions), not for Checked Exceptions

-> We can customize rollback behaviour using:

		@Transactional(rollbackFor = Exception.class)

-> We can also configure Propagation and Isolation levels using @Transactional attributes

		@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)

Interview Answer (Short):
"Spring Transaction Management internally works using AOP and Proxy Pattern. When we use @Transactional, Spring wraps the bean in a Proxy. Every call to the method first goes through this proxy, which starts a transaction before the method executes, and based on whether the method completes successfully or throws an exception, the proxy either commits or rolls back the transaction. By default, rollback happens only for unchecked/runtime exceptions."
