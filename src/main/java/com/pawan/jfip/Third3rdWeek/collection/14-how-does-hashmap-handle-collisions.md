# 14) How does HashMap handle collisions ?

## HashMap's Collision Handling Strategy

HashMap handles collisions differently depending on the Java version:

### Before Java 7: Separate Chaining with LinkedList

	-> When collision occurs, HashMap stores multiple entries in the same bucket as a LINKED LIST
	-> Each bucket contains a reference to the first node, and each node has a "next" reference pointing to the next node in the chain
	-> During lookup, HashMap traverses the linked list using equals() to find the exact key

### Java 7: Improved Separate Chaining

	-> Still used linked list for collision handling, but with some optimizations

### Java 8 and later: Hybrid Approach - LinkedList + Red-Black Tree

	-> HashMap uses a THRESHOLD-based approach:

			1) If a bucket has FEW collisions (≤ 8 entries by default - "TREEIFY_THRESHOLD"):
					-> Uses LINKED LIST (same as before)

			2) If a bucket has MANY collisions (> 8 entries):
					-> Converts the linked list into a BALANCED RED-BLACK TREE
					-> This improves worst-case lookup time from O(n) to O(log n) for that bucket

		-> When the number of entries in a tree bucket falls below 6 ("UNTREEIFY_THRESHOLD"), it converts back to linked list

## Why the change in Java 8?

		-> With poor hashCode() implementation, many keys could end up in the same bucket
		-> Linked list traversal becomes O(n) in worst case, severely impacting performance
		-> Red-Black Tree ensures O(log n) worst-case performance even with many collisions

## Example of collision handling:

```java
//Imagine keys "Aa" and "BB" both hash to bucket index 5
map.put("Aa", "value1"); //bucket 5: ["Aa" -> value1]
map.put("BB", "value2"); //collision in bucket 5: ["Aa" -> value1] -> ["BB" -> value2]

//When getting "BB":
//1) Calculate bucket index = 5
//2) Traverse bucket 5's chain: compare "Aa" (not equal), then "BB" (equal) -> found
```

## Performance Impact:

		-> Best case (no collisions): O(1)
		-> Average case (few collisions): O(1) - linked list traversal is very short
		-> Worst case before Java 8: O(n) - many collisions in one bucket
		-> Worst case Java 8+: O(log n) - tree bucket with many collisions

## Interview Answer (Short):

"HashMap handles collisions using separate chaining. Before Java 8, it used linked lists in each bucket to store colliding entries. From Java 8 onwards, it uses a hybrid approach: if a bucket has few collisions (≤8 entries), it uses a linked list, but if there are many collisions (>8 entries), it converts that bucket's linked list into a balanced Red-Black Tree. This ensures that even in the worst case with many collisions, the lookup time improves from O(n) to O(log n), significantly better performance for scenarios with poor hash distribution."
