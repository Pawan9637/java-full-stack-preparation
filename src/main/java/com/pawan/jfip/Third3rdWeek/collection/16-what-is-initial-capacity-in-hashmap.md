# 16) What is Initial Capacity in HashMap ?

## Initial Capacity

	-> Initial Capacity is the NUMBER OF BUCKETS created when a HashMap is first instantiated
	-> Default initial capacity is 16
	-> HashMap always uses a capacity that is a POWER OF 2 (for efficient hash calculation using bitwise operations)

## Why initial capacity matters:

		1) If capacity is TOO SMALL -> frequent resizing (expensive operation) as the map grows
		2) If capacity is TOO LARGE -> wasted memory (many empty buckets)

## How resizing works:

		-> When HashMap resizes, it DOUBLES the capacity and REHASHES all existing entries
		-> Resizing is expensive: creates new array, recalculates bucket positions for all entries

## Default behavior:

```java
Map<String, String> map = new HashMap<>(); //capacity = 16, loadFactor = 0.75
//Will resize when size > 16 * 0.75 = 12
```

## Setting custom initial capacity:

```java
//If we expect to store 1000 elements
Map<String, String> map = new HashMap<>(1000); //capacity = 1000 (actually 1024 - next power of 2)
```

## Best practice for initial capacity:

		-> If you know the APPROXIMATE number of elements you'll store, set initial capacity accordingly
		-> Formula: capacity = expected_elements / load_factor
		-> Example: expecting 1000 elements with default load factor 0.75:
				capacity = 1000 / 0.75 ≈ 1333 → use 2048 (next power of 2)

## Example with proper capacity planning:

```java
//Expecting 1000 elements
int expectedSize = 1000;
float loadFactor = 0.75f;
int capacity = (int) (expectedSize / loadFactor) + 1; //1334
Map<String, String> map = new HashMap<>(capacity); //will use 2048 (next power of 2)
```

## Important note about power of 2:

		-> HashMap always rounds capacity up to the nearest power of 2
		-> This allows efficient bucket index calculation: index = hash & (capacity - 1)
		-> If you specify capacity = 1000, HashMap will actually use 1024 (2^10)

## Interview Answer (Short):

"Initial capacity in HashMap is the number of buckets created when the HashMap is instantiated, with a default of 16. Setting an appropriate initial capacity is important because HashMap resizes by doubling capacity and rehashing all entries when the load factor threshold is exceeded, which is an expensive operation. If you know approximately how many elements you'll store, you should set initial capacity to expected_size / load_factor to avoid frequent resizing. HashMap always uses a capacity that's a power of 2 for efficient hash calculations using bitwise operations."
