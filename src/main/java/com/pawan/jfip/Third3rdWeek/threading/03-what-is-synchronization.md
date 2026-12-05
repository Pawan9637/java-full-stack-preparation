# 03) What is Synchronization ?

-> Synchronization is a MECHANISM used to CONTROL ACCESS of MULTIPLE THREADS to a SHARED RESOURCE (Ex: a SHARED variable, an OBJECT, a FILE), to PREVENT DATA INCONSISTENCY/CORRUPTION caused by CONCURRENT access

-> WITHOUT Synchronization, IF MULTIPLE Threads SIMULTANEOUSLY READ and MODIFY a SHARED resource, it CAN lead to:

		1) Race Conditions (UNPREDICTABLE results, DEPENDING on TIMING of thread EXECUTION)
		2) Data INCONSISTENCY/CORRUPTION (Ex: a SHARED COUNTER variable ending up with an INCORRECT final VALUE)

-> Java provides the "synchronized" KEYWORD to ACHIEVE Synchronization

-> When a Thread ENTERS a synchronized BLOCK/METHOD, it ACQUIRES a LOCK (MONITOR) on the SPECIFIED object - ANY OTHER Thread TRYING to ENTER the SAME synchronized block/method on the SAME object MUST WAIT UNTIL the FIRST Thread RELEASES the lock

Ex (WITHOUT Synchronization - RACE CONDITION problem)::

	class Counter {
		private int count = 0;

		public void increment() {
			count++;  //NOT ATOMIC - actually 3 STEPS: READ count, ADD 1, WRITE BACK -> MULTIPLE threads can INTERLEAVE these steps INCORRECTLY
		}
	}

	//If 2 Threads CALL increment() 1000 times EACH SIMULTANEOUSLY, FINAL count MIGHT be LESS than 2000 (DUE to RACE CONDITION)

Ex (WITH Synchronization - SAFE)::

	class Counter {
		private int count = 0;

		public synchronized void increment() {  //SYNCHRONIZED method
			count++;  //NOW only ONE thread can EXECUTE this method AT A TIME, on THIS object
		}
	}

	//NOW, FINAL count will be CORRECTLY 2000 (NO race condition)

Interview Answer (Short):
"Synchronization is a mechanism to control access of multiple threads to a shared resource, preventing race conditions and data corruption that can occur when multiple threads concurrently read and modify shared state. Java provides the synchronized keyword, which ensures that when a thread enters a synchronized block or method, it acquires a lock on the specified object, and any other thread trying to access the same synchronized code on the same object must wait until the lock is released."
