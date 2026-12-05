# What is Transaction Management in Spring

---------------------------------------------------------------------------------------------
20) What is Transaction Management in Spring ?
---------------------------------------------------------------------------------------------

-> Transaction: A group of operations which should be executed as a single unit of work

-> Either ALL operations in the transaction should be successful (COMMIT), or if any operation fails, ALL changes should be undone (ROLLBACK)

-> Example: Bank Fund Transfer

		1) Debit amount from Account A
		2) Credit amount to Account B

-> If step 1 succeeds but step 2 fails, then step 1 should also be rolled back (otherwise money is lost from Account A without reaching Account B)

-> This is where Transaction Management comes into picture

=> Spring provides Transaction Management support to handle such scenarios

-> Spring Transaction Management follows ACID properties:

		A - Atomicity   (all operations succeed or none)
		C - Consistency (data remains consistent before & after transaction)
		I - Isolation   (one transaction doesn't affect another)
		D - Durability  (once committed, data is permanently saved)

-> Spring provides @Transactional annotation to manage transactions declaratively

Ex::

	@Service
	public class AccountServiceImpl implements AccountService {

		@Transactional
		public void transferAmount(String fromAcc, String toAcc, double amount) {

			debitAmount(fromAcc, amount);  //step 1
			creditAmount(toAcc, amount);   //step 2
		}
	}

-> If any exception occurs inside this method, Spring will automatically ROLLBACK both operations

Note: Without @Transactional, even if step 2 fails, step 1 changes would remain committed in database (data inconsistency)

Interview Answer (Short):
"Transaction Management in Spring is a mechanism to group multiple operations into a single unit of work, following ACID properties, so that either all operations succeed (commit) or none of them are applied (rollback) in case of failure. Spring provides @Transactional annotation to manage transactions declaratively, without writing manual commit/rollback code."
