# 09) How HashMap works internally ?

-> HashMap internally uses an ARRAY of "Buckets" (also called "Nodes" or "Entries"), where each bucket can hold one or more Key-Value pairs

-> Each bucket position is determined using the HASH CODE of the Key

## Step-by-step internal working when we call map.put(key, value):

1) Calculate hashCode() of the Key

		-> HashMap calls key.hashCode() to get the initial hash value

2) Apply Hash Function (Spreading/Mixing)

		-> HashMap applies its OWN internal hash function on top of the key's hashCode() to "spread" the bits better (reduces clustering, improves distribution)

3) Determine Bucket Index

		-> Bucket Index = hash & (n - 1)   [where n = current array capacity/length, this is equivalent to hash % n for power-of-2 sized arrays, but faster using bitwise AND]

4) Check if Bucket is Empty or Already Occupied

		-> If EMPTY -> directly create a new Node (Key, Value, hash, next=null) and place it there

		-> If OCCUPIED (Collision) -> compare the new key with existing key(s) in that bucket using equals() method:

				a) If an EQUAL key is found -> UPDATE the value for that existing key

				b) If NO equal key found -> ADD the new Node to that bucket (forms a LinkedList chain in that bucket - this handles Collision)

5) Resize (if needed)

		-> Once number of entries exceeds (capacity * loadFactor) threshold, HashMap automatically RESIZES (doubles capacity) and REHASHES all existing entries into new bucket positions

## When we call map.get(key):

		1) Calculate hash of the key (same process as above)
		2) Find the bucket index
		3) Traverse the bucket's chain (if multiple entries exist there due to collision), using equals() to find the EXACT matching key
		4) Return the corresponding value (or null if not found)

## Important Note (Java 8 enhancement): If a SINGLE bucket has TOO MANY collisions (more than 8 entries by default - "TREEIFY_THRESHOLD"), Java 8 CONVERTS that bucket's LinkedList into a BALANCED RED-BLACK TREE, improving worst-case lookup time from O(n) to O(log n) for that bucket

## Interview Answer (Short):

"HashMap internally uses an array of buckets, where the bucket index is determined by applying a hash function on the key's hashCode(). When we put a key-value pair, HashMap calculates the bucket index, and if that bucket already has entries (collision), it compares keys using equals() to either update an existing entry or add a new one to that bucket's chain. From Java 8 onwards, if a single bucket has too many collisions, that bucket's internal linked list is converted into a Red-Black tree for better worst-case performance, improving lookup from O(n) to O(log n) in that bucket."
