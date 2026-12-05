# 05) What is Race Condition ?

-> A Race Condition occurs when MULTIPLE THREADS ACCESS and MODIFY a SHARED RESOURCE CONCURRENTLY, and the FINAL OUTCOME/RESULT DEPENDS on the UNPREDICTABLE TIMING/ORDER in WHICH the THREADS EXECUTE (THREADS are "RACING" against EACH OTHER, and the RESULT VARIES DEPENDING on WHO "WINS" the RACE)

-> This typically HAPPENS when an OPERATION that LOOKS LIKE a SINGLE STEP is ACTUALLY MULTIPLE STEPS INTERNALLY (NOT ATOMIC), ALLOWING THREADS to INTERLEAVE THEIR EXECUTION IN-BETWEEN those STEPS

Classic Example (Increment OPERATION is NOT ATOMIC)::

	class Counter {
		private int count = 0;

		public void increment() {
			count++;  //INTERNALLY 3 STEPS: 1) READ count  2) ADD 1  3) WRITE BACK to count
		}
	}

-> SCENARIO: TWO Threads (T1 and T2) BOTH CALL increment() AT (NEARLY) the SAME Time, WHEN count = 5

		Step-by-step INTERLEAVING (showing the PROBLEM)::

				T1: READS count (VALUE = 5)
				T2: READS count (VALUE = 5)        <- BOTH Threads READ the SAME OLD value, BEFORE EITHER has WRITTEN BACK
				T1: ADDS 1 (LOCAL result = 6)
				T2: ADDS 1 (LOCAL result = 6)
				T1: WRITES BACK count = 6
				T2: WRITES BACK count = 6           <- T2 OVERWRITES with the SAME value 6 (SHOULD have BEEN 7!)

		-> EXPECTED FINAL VALUE: count = 7 (5 + 1 + 1)
		-> ACTUAL FINAL VALUE (DUE to RACE CONDITION): count = 6  (ONE INCREMENT was LOST!)

How to FIX/PREVENT Race Conditions ?

		1) Using "synchronized" KEYWORD (METHOD or BLOCK) -> ENSURES ONLY ONE Thread can EXECUTE the CRITICAL SECTION AT A TIME

				public synchronized void increment() {
					count++;
				}

		2) Using ATOMIC CLASSES (java.util.concurrent.atomic PACKAGE) -> Ex: AtomicInteger, AtomicLong -> PROVIDE LOCK-FREE, THREAD-SAFE OPERATIONS USING CAS (Compare-And-Swap) INTERNALLY

				AtomicInteger atomicCount = new AtomicInteger(0);
				atomicCount.incrementAndGet();  //THREAD-SAFE increment, NO explicit LOCKING needed

		3) Using "volatile" KEYWORD -> ONLY HELPS with VISIBILITY of CHANGES ACROSS Threads, but DOES NOT MAKE COMPOUND OPERATIONS (LIKE increment) ATOMIC by ITSELF (we'll COVER this DETAIL in the VOLATILE question)

		4) Using LOCKS from java.util.concurrent.locks PACKAGE -> Ex: ReentrantLock, PROVIDES MORE ADVANCED LOCKING CAPABILITIES (Ex: tryLock(), TIMED locking)

Interview Answer (Short):
"A Race Condition occurs when multiple threads access and modify a shared resource concurrently, and the final result depends unpredictably on the timing of their execution - typically because an operation that looks like a single step (like count++) is actually multiple internal steps, allowing threads to interleave between them and lose updates. We prevent race conditions using the synchronized keyword to ensure only one thread executes the critical section at a time, or by using Atomic classes like AtomicInteger which provide lock-free, thread-safe operations using CAS internally."
