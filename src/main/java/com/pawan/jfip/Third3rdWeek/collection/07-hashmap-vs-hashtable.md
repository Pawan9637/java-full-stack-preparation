# 07) HashMap Vs Hashtable

## HashMap

	-> NOT Thread-Safe (methods are NOT synchronized)
	-> Allows ONE null key and MULTIPLE null values
	-> Faster performance (no synchronization overhead)
	-> Part of Collections Framework (introduced in Java 1.2)
	-> Iteration done using Iterator (fail-fast behavior)

## Hashtable

	-> Thread-Safe (ALL methods are synchronized internally)
	-> Does NOT allow null key OR null values (throws NullPointerException if attempted)
	-> Slower performance (due to synchronization overhead, even for single-threaded use)
	-> Legacy class (available since Java 1.0, before Collections Framework)
	-> Iteration done using Enumerator (legacy, fail-safe behavior - mostly)

### Note: Hashtable is considered a LEGACY/OBSOLETE class now (similar to Vector). For thread-safe Map operations in modern projects, we use ConcurrentHashMap instead

## Interview Answer (Short):

"HashMap is not thread-safe, allows one null key and multiple null values, and offers better performance. Hashtable is a legacy, thread-safe class (all methods synchronized) but doesn't allow any null keys or values and has slower performance. In modern real-time projects, Hashtable is rarely used - we use ConcurrentHashMap instead when thread-safety is required for Map operations."
