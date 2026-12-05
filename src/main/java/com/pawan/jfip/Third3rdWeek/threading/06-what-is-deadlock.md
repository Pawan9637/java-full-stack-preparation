# 06) What is Deadlock ?

-> Deadlock is a SITUATION WHERE TWO (or MORE) THREADS are BLOCKED FOREVER, EACH WAITING for a LOCK/RESOURCE that the OTHER Thread is HOLDING, RESULTING in NEITHER Thread BEING ABLE to PROCEED

-> CLASSIC SCENARIO: Thread A HOLDS Lock 1 and WANTS Lock 2; Thread B HOLDS Lock 2 and WANTS Lock 1 -> BOTH WAIT FOREVER for EACH OTHER (CIRCULAR WAITING)

Ex (CLASSIC Deadlock SCENARIO)::

	class BankAccount {

		public void transfer(BankAccount target, double amount) {

			synchronized (this) {            //LOCKS "this" account FIRST
				synchronized (target) {       //THEN TRIES to LOCK the "target" account
					//transfer LOGIC
				}
			}
		}
	}

	//SCENARIO:
	Thread T1: accountA.transfer(accountB, 100);   //LOCKS accountA, THEN TRIES to LOCK accountB
	Thread T2: accountB.transfer(accountA, 50);    //LOCKS accountB, THEN TRIES to LOCK accountA

	//IF T1 LOCKS accountA, AND (AT THE SAME TIME) T2 LOCKS accountB:
	//T1 is NOW WAITING for accountB (HELD by T2)
	//T2 is NOW WAITING for accountA (HELD by T1)
	//-> DEADLOCK! BOTH Threads WAIT FOREVER, NEITHER can PROCEED

4 NECESSARY CONDITIONS for Deadlock to OCCUR (ALL 4 MUST be PRESENT SIMULTANEOUSLY):

		1) Mutual Exclusion -> AT LEAST ONE RESOURCE MUST be HELD in a NON-SHAREABLE MODE (ONLY ONE Thread can USE it AT A TIME)

		2) Hold and Wait -> A Thread is HOLDING AT LEAST ONE RESOURCE, AND WAITING to ACQUIRE ADDITIONAL RESOURCES HELD by OTHER Threads

		3) No Preemption -> RESOURCES CANNOT be FORCIBLY TAKEN AWAY from a Thread; they CAN ONLY be RELEASED VOLUNTARILY by the Thread HOLDING them

		4) Circular Wait -> A CIRCULAR CHAIN of TWO or MORE Threads EXISTS, WHERE EACH Thread is WAITING for a RESOURCE HELD by the NEXT Thread IN the CHAIN

How to PREVENT Deadlock ? (Real-time STRATEGIES)

		1) LOCK ORDERING -> ALWAYS ACQUIRE LOCKS in a CONSISTENT, PREDEFINED ORDER ACROSS ALL Threads (Ex: ALWAYS LOCK the ACCOUNT WITH the SMALLER ID FIRST, REGARDLESS of WHICH account is the "SOURCE" or "TARGET")

				Ex (FIXED VERSION of EARLIER example)::

					public void transfer(BankAccount target, double amount) {

						BankAccount firstLock = (this.id < target.id) ? this : target;
						BankAccount secondLock = (this.id < target.id) ? target : this;

						synchronized (firstLock) {
							synchronized (secondLock) {
								//transfer logic - NOW ALWAYS LOCKS in SAME ORDER, REGARDLESS of CALLER, PREVENTS CIRCULAR WAIT
							}
						}
					}

		2) USE "tryLock()" WITH TIMEOUT (from ReentrantLock) -> INSTEAD of WAITING FOREVER for a LOCK, a Thread can TRY to ACQUIRE a LOCK FOR a LIMITED TIME, and BACK OFF/RETRY IF UNSUCCESSFUL (AVOIDS INDEFINITE WAITING)

		3) AVOID NESTED LOCKS WHEREVER POSSIBLE -> REDESIGN CODE to MINIMIZE SITUATIONS WHERE a Thread NEEDS to HOLD MULTIPLE LOCKS SIMULTANEOUSLY

		4) USE a SINGLE LOCK FOR RELATED OPERATIONS (INSTEAD of MULTIPLE FINE-GRAINED LOCKS) WHERE PRACTICAL, to REDUCE the CHANCE of CIRCULAR DEPENDENCIES

Interview Answer (Short):
"Deadlock is a situation where two or more threads are blocked forever, each waiting for a lock held by the other, resulting in neither being able to proceed - the classic example being two threads trying to transfer money between two bank accounts in opposite order, each locking one account and waiting for the other. Deadlock requires four conditions to occur simultaneously - mutual exclusion, hold-and-wait, no preemption, and circular wait - and we prevent it primarily through consistent lock ordering across all threads, or by using tryLock() with a timeout instead of waiting indefinitely for a lock."
