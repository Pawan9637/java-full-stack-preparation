# 04) Synchronized Method Vs Synchronized Block

Synchronized Method

	-> The ENTIRE METHOD is SYNCHRONIZED (LOCK is ACQUIRED for the WHOLE DURATION of the METHOD's EXECUTION)
	-> LOCK is ACQUIRED on:

			1) "this" object (the CURRENT instance) -> for NON-STATIC synchronized methods
			2) The CLASS object (Ex: ClassName.class) -> for STATIC synchronized methods

	-> SIMPLER to WRITE (just ADD "synchronized" KEYWORD before the METHOD signature)
	-> LESS FLEXIBLE -> LOCKS the ENTIRE method, EVEN IF only a SMALL PORTION of the CODE ACTUALLY needs SYNCHRONIZATION (CAN cause UNNECESSARY PERFORMANCE OVERHEAD if the METHOD has SOME non-critical CODE TOO)

	Ex::
		public synchronized void updateBalance(double amount) {
			//ENTIRE method body is SYNCHRONIZED
			this.balance += amount;
		}

Synchronized Block

	-> ONLY a SPECIFIC PORTION/BLOCK of CODE WITHIN a method is SYNCHRONIZED (NOT the ENTIRE method)
	-> We EXPLICITLY SPECIFY WHICH OBJECT's LOCK to ACQUIRE (GIVES us MORE CONTROL - we CAN even LOCK on a DIFFERENT object THAN "this")
	-> MORE FLEXIBLE and EFFICIENT -> we can KEEP NON-CRITICAL code OUTSIDE the synchronized BLOCK, REDUCING the TIME the LOCK is HELD (LESS CONTENTION, BETTER PERFORMANCE in MULTI-THREADED scenarios)

	Ex::
		public void updateBalance(double amount) {

			//Some NON-CRITICAL code (does NOT need synchronization) - runs WITHOUT any LOCK
			System.out.println("Processing update for amount: " + amount);

			synchronized (this) {  //ONLY this BLOCK is SYNCHRONIZED
				this.balance += amount;
			}

			//More NON-CRITICAL code AFTER the synchronized block
			System.out.println("Update completed");
		}

Why PREFER Synchronized Block OVER Synchronized Method (Real-time GUIDANCE) ?

		-> In REAL-TIME PROJECTS, Synchronized Block is GENERALLY PREFERRED, BECAUSE:

				1) BETTER PERFORMANCE -> LOCK is HELD for the SHORTEST POSSIBLE time (ONLY for the TRULY CRITICAL section), REDUCING THREAD CONTENTION/WAITING TIME

				2) MORE GRANULAR CONTROL -> we can LOCK on a SPECIFIC object (Ex: a DEDICATED LOCK object), INSTEAD of ALWAYS locking on "this" (WHICH MIGHT be UNNECESSARILY RESTRICTIVE if MULTIPLE UNRELATED synchronized methods EXIST on the SAME object)

Interview Answer (Short):
"Synchronized Method locks the entire method for its full duration, acquiring a lock on 'this' for instance methods or the Class object for static methods - simple to write but can cause unnecessary performance overhead if only part of the method is actually critical. Synchronized Block allows us to synchronize only a specific critical section of code, giving us explicit control over which object's lock to acquire, and keeping the lock held for the shortest possible time, which generally makes it the preferred, more performant approach in real-time multi-threaded applications."
