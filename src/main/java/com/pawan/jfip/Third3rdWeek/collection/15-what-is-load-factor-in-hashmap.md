# 15) What is Load Factor in HashMap ?

## Load Factor

	-> Load Factor is a THRESHOLD that determines when HashMap should be RESIZED (increased in capacity)
	-> It's a float value between 0.0 and 1.0 (default is 0.75)

## How it works:

		-> HashMap calculates: current_size / capacity = load_factor_ratio
		-> When this ratio EXCEEDS the load factor threshold, HashMap automatically RESIZES (doubles its capacity)

## Default Load Factor: 0.75 (75%)

		-> Means HashMap will resize when it's 75% full
		-> This is a BALANCE between:

				1) Memory usage (lower load factor = more empty buckets = more memory waste)
				2) Performance (higher load factor = more collisions = slower operations)

## Example with default load factor (0.75):

```java
Map<String, String> map = new HashMap<>(); //default capacity = 16, load factor = 0.75
//Resize threshold = 16 * 0.75 = 12

//When we add the 13th element (size becomes 13 > 12), HashMap will resize:
//1) Create new array with double capacity (32)
//2) Rehash all existing entries into new bucket positions
```

## Impact of different load factors:

		1) LOWER load factor (e.g., 0.5):
				-> More frequent resizing
				-> Better performance (fewer collisions)
				-> More memory usage (more empty buckets)

		2) HIGHER load factor (e.g., 0.9):
				-> Less frequent resizing
				-> Worse performance (more collisions)
				-> Less memory usage (fewer empty buckets)

## When to customize load factor:

		1) Memory-constrained environments -> use HIGHER load factor (e.g., 0.85)
		2) Performance-critical applications -> use LOWER load factor (e.g., 0.65)

## Constructor with custom load factor:

```java
Map<String, String> map = new HashMap<>(16, 0.5f); //capacity=16, loadFactor=0.5
```

## Interview Answer (Short):

"Load factor in HashMap is a threshold (default 0.75) that determines when the HashMap should resize. When the number of entries exceeds capacity multiplied by load factor, HashMap automatically doubles its capacity and rehashes all entries. A lower load factor reduces collisions but uses more memory, while a higher load factor saves memory but may degrade performance due to increased collisions. The default 0.75 provides a good balance between memory usage and performance for most use cases."
