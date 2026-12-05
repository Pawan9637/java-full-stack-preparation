# 07) What is volatile Keyword ?

-> "volatile" is a KEYWORD applied to INSTANCE VARIABLES, used to ENSURE that CHANGES MADE to that VARIABLE by ONE THREAD are IMMEDIATELY VISIBLE to ALL OTHER THREADS

-> To UNDERSTAND WHY this is NEEDED, we NEED to UNDERSTAND a CONCEPT called "Thread-Local CACHING" / "CPU CACHE VISIBILITY PROBLEM":

		-> For PERFORMANCE REASONS, EACH Thread MAY KEEP its OWN LOCAL CACHED copy of a VARIABLE (IN CPU REGISTERS/CACHE), INSTEAD of ALWAYS READING/WRITING DIRECTLY to MAIN MEMORY (RAM)

		-> THIS MEANS: IF Thread A UPDATES a SHARED VARIABLE, Thread B MIGHT NOT see that UPDATE IMMEDIATELY (Thread B MIGHT STILL be READING its OWN STALE, CACHED COPY of the VARIABLE)

-> DECLARING a VARIABLE as "volatile" ENSURES:

		1) EVERY READ of that VARIABLE ALWAYS GOES DIRECTLY to MAIN MEMORY (NOT a CACHED copy)
		2) EVERY WRITE to that VARIABLE is IMMEDIATELY FLUSHED to MAIN MEMORY (VISIBLE to ALL OTHER Threads RIGHT AWAY)

Ex (PROBLEM WITHOUT volatile - Thread MIGHT NEVER SEE the Update, INFINITE Loop RISK)::

	class Worker {
		private boolean running = true;  //NOT volatile - PROBLEM!

		public void run() {
			while (running) {
				//DO SOME WORK...
			}
			System.out.println("Worker STOPPED");
		}

		public void stop() {
			running = false;  //ANOTHER Thread CALLS this to STOP the worker
		}
	}

	//PROBLEM: The WORKER Thread MIGHT KEEP a CACHED copy of "running" = true,
	//and NEVER "SEE" the UPDATE made by ANOTHER Thread CALLING stop() -> RESULTING in an INFINITE LOOP (or AT LEAST, a SIGNIFICANT DELAY before NOTICING the CHANGE)

Ex (SOLUTION using volatile)::

	class Worker {
		private volatile boolean running = true;  //volatile - GUARANTEES VISIBILITY

		public void run() {
			while (running) {
				//DO SOME WORK
			}
			System.out.println("Worker STOPPED");
		}

		public void stop() {
			running = false;  //THIS UPDATE is NOW IMMEDIATELY VISIBLE to the WORKER thread
		}
	}

IMPORTANT LIMITATION of volatile (COMMON INTERVIEW TRAP): volatile ONLY GUARANTEES VISIBILITY, it does NOT GUARANTEE ATOMICITY for COMPOUND OPERATIONS

	Ex (volatile DOES NOT PREVENT Race Conditions for COMPOUND operations LIKE increment)::

		private volatile int count = 0;

		public void increment() {
			count++;  //STILL NOT ATOMIC! volatile ONLY ENSURES VISIBILITY of READS/WRITES, NOT that READ-MODIFY-WRITE HAPPENS as a SINGLE ATOMIC STEP
		}

		//If MULTIPLE Threads CALL increment() CONCURRENTLY, we CAN STILL LOSE UPDATES (RACE CONDITION), EVEN THOUGH count is volatile!
		//For THIS scenario, we STILL NEED synchronized OR AtomicInteger, NOT JUST volatile

Interview Answer (Short):
"volatile is a keyword applied to instance variables to ensure that changes made by one thread are immediately visible to all other threads, by forcing every read and write to go directly to main memory instead of a thread's local cached copy. However, a common interview trap is that volatile only guarantees visibility, not atomicity - for compound operations like count++ (which is actually read-modify-write), volatile alone is not enough to prevent race conditions; we still need synchronized or Atomic classes like AtomicInteger for that."
