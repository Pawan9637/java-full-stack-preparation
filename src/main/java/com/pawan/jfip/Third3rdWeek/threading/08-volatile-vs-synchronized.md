# 08) volatile Vs synchronized

volatile
	-> PROVIDES ONLY VISIBILITY GUARANTEE (CHANGES made by ONE Thread are IMMEDIATELY VISIBLE to OTHERS)
	-> Does NOT PROVIDE ATOMICITY (DOES NOT MAKE COMPOUND OPERATIONS LIKE count++ THREAD-SAFE)
	-> Does NOT PROVIDE MUTUAL EXCLUSION (DOES NOT LOCK ANYTHING - MULTIPLE Threads CAN STILL READ/WRITE SIMULTANEOUSLY, JUST with GUARANTEED VISIBILITY of EACH UPDATE)
	-> LIGHTWEIGHT, FASTER (NO LOCKING OVERHEAD)
	-> APPLIES ONLY to Variables (CANNOT be APPLIED to METHODS or BLOCKS)
	-> Use WHEN: a SINGLE Thread WRITES a VALUE, and MULTIPLE Threads ONLY READ it (Ex: a SIMPLE "running" FLAG, a CONFIGURATION VALUE that's READ FREQUENTLY but WRITTEN RARELY)

synchronized
	-> PROVIDES BOTH VISIBILITY AND ATOMICITY (MUTUAL EXCLUSION)
	-> ENSURES ONLY ONE Thread can EXECUTE the SYNCHRONIZED CODE AT A TIME (TRUE LOCKING)
	-> SAFE for COMPOUND OPERATIONS (Ex: count++, OR ANY MULTI-STEP LOGIC INVOLVING SHARED STATE)
	-> HEAVIER, SLOWER (LOCKING/UNLOCKING has PERFORMANCE OVERHEAD, AND Threads MAY have to WAIT/BLOCK)
	-> CAN be APPLIED to Methods AND BLOCKS
	-> Use WHEN: MULTIPLE Threads NEED to READ AND WRITE a SHARED RESOURCE, AND the OPERATION INVOLVES MULTIPLE STEPS THAT MUST be TREATED as a SINGLE ATOMIC UNIT

Quick DECISION Guide:

		-> SIMPLE FLAG/STATUS VARIABLE, READ by MULTIPLE Threads, WRITTEN by ONE -> volatile is ENOUGH

		-> SHARED COUNTER, SHARED COLLECTION, ANY COMPOUND READ-MODIFY-WRITE OPERATION -> NEED synchronized (OR AtomicInteger/ConcurrentHashMap ETC, for BETTER PERFORMANCE THAN BLANKET synchronized)

Interview Answer (Short):
"volatile only guarantees visibility of changes across threads, without providing atomicity or mutual exclusion - it's lightweight and suitable for simple flag variables written by one thread and read by others. synchronized provides both visibility AND atomicity through true locking, ensuring only one thread executes the critical section at a time, making it suitable for compound operations on shared state, but it comes with more performance overhead due to threads potentially blocking and waiting for the lock."
