# 09) What is ConcurrentHashMap ?

(Note: We covered this EXTENSIVELY in OUR PREVIOUS Collections Framework notes - here's a CONCISE RECAP FOCUSED on the MULTITHREADING/CONCURRENCY ANGLE)

-> ConcurrentHashMap (java.util.concurrent.ConcurrentHashMap) is a THREAD-SAFE IMPLEMENTATION of the Map INTERFACE, SPECIFICALLY DESIGNED for HIGH-PERFORMANCE Access in MULTI-THREADED/CONCURRENT ENVIRONMENTS

-> UNLIKE Hashtable (WHICH LOCKS the ENTIRE MAP for EVERY operation), ConcurrentHashMap ACHIEVES THREAD-SAFETY WITHOUT LOCKING the ENTIRE MAP:

		-> Java 7 and EARLIER: USED SEGMENT-BASED LOCKING (DIVIDED the MAP into MULTIPLE SEGMENTS, EACH with its OWN LOCK)

		-> Java 8 and LATER: REMOVED SEGMENTS, USES a COMBINATION of CAS (Compare-And-Swap) OPERATIONS FOR LOCK-FREE UPDATES IN MOST CASES, PLUS SYNCHRONIZED BLOCKS ONLY ON the SPECIFIC BUCKET/NODE BEING MODIFIED (WHEN a COLLISION ACTUALLY OCCURS)

-> KEY BENEFITS for MULTITHREADING:

		1) MULTIPLE Threads can READ CONCURRENTLY WITHOUT any LOCKING (using VOLATILE FIELDS for VISIBILITY)
		2) MULTIPLE Threads can WRITE to DIFFERENT BUCKETS/PARTS of the MAP SIMULTANEOUSLY, WITHOUT BLOCKING EACH OTHER
		3) MUCH BETTER PERFORMANCE THAN Hashtable OR Collections.synchronizedMap() (BOTH of WHICH LOCK the ENTIRE MAP for EVERY SINGLE OPERATION)

Ex (Real-time USAGE - SHARED CACHE ACCESSED by MULTIPLE Threads)::

	Map<String, Product> productCache = new ConcurrentHashMap<>();

	//MULTIPLE Threads CAN SAFELY CALL THESE CONCURRENTLY, WITHOUT EXTERNAL synchronization:
	productCache.put("P101", product);
	Product p = productCache.get("P101");

-> IMPORTANT METHODS USEFUL in MULTI-THREADED SCENARIOS:

		putIfAbsent(key, value)   -> INSERTS ONLY IF the KEY does NOT ALREADY EXIST (ATOMIC OPERATION, AVOIDS RACE CONDITIONS WHEN MULTIPLE Threads MIGHT TRY to INSERT the SAME KEY SIMULTANEOUSLY)

		computeIfAbsent(key, function) -> ATOMICALLY COMPUTES AND INSERTS a VALUE IF the KEY is ABSENT (COMMONLY USED for LAZY INITIALIZATION of CACHE ENTRIES, THREAD-SAFELY)

		Ex::
			productCache.computeIfAbsent("P102", key -> fetchProductFromDatabase(key));
			//IF "P102" is NOT PRESENT, ATOMICALLY COMPUTES AND INSERTS the VALUE (NO RACE CONDITION, EVEN IF MULTIPLE Threads CALL this SIMULTANEOUSLY for the SAME KEY)

Interview Answer (Short):
"ConcurrentHashMap is a thread-safe Map implementation designed for high-performance concurrent access, achieving thread-safety without locking the entire map - using CAS operations and fine-grained, per-bucket synchronized blocks in Java 8+, instead of the single, full-map lock used by the legacy Hashtable. It allows multiple threads to read concurrently without any locking, and write to different parts of the map simultaneously without blocking each other, making it the standard choice for thread-safe caching layers in real-time multi-threaded applications, especially with atomic methods like putIfAbsent() and computeIfAbsent() that help avoid race conditions during cache population."
