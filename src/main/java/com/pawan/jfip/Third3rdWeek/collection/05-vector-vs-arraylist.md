# 05) Vector Vs ArrayList

## Vector

	-> Thread-Safe (all methods are SYNCHRONIZED internally)
	-> Slower performance due to synchronization overhead (even in single-threaded scenarios)
	-> Legacy class (available since Java 1.0, before Collections Framework was introduced in Java 1.2)
	-> Increases capacity by DOUBLING the array size when full (growth factor = 100% increase)
	-> Rarely used in modern real-time projects

## ArrayList

	-> NOT Thread-Safe (no synchronization, methods are NOT synchronized)
	-> Faster performance (no synchronization overhead)
	-> Part of standard Collections Framework (introduced in Java 1.2)
	-> Increases capacity by 50% (growth factor) when full (in most JVM implementations)
	-> Widely and commonly used in real-time projects

## If we need Thread-Safety in real-time projects, what do we use instead of Vector ?

		-> Vector is considered a LEGACY/OBSOLETE class now

		-> Modern alternatives for Thread-Safe List operations:

				1) Collections.synchronizedList(new ArrayList<>())  -> wraps ArrayList to make it synchronized

				2) CopyOnWriteArrayList (from java.util.concurrent package) -> better performance for READ-HEAVY, WRITE-RARE scenarios (commonly used in real-time multi-threaded applications)

## Interview Answer (Short):

"Vector is a legacy, thread-safe class where all methods are synchronized, making it slower due to synchronization overhead, even when thread-safety isn't needed. ArrayList is not thread-safe but faster, and is the standard, widely-used choice in real-time projects. If thread-safety is required, modern projects prefer CopyOnWriteArrayList or Collections.synchronizedList() instead of using the legacy Vector class."
