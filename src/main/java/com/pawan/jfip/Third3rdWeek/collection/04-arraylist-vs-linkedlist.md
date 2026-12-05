# 04) ArrayList Vs LinkedList

## ArrayList

	-> Internally implemented using a DYNAMIC ARRAY
	-> Retrieval/Get operation is FAST -> O(1) constant time (direct index-based access, like array indexing)
	-> Insertion/Deletion in the MIDDLE is SLOW -> O(n), because elements need to be SHIFTED to maintain contiguous array structure
	-> Insertion/Deletion at the END is generally fast (unless array needs resizing)
	-> Memory: Stores elements in CONTIGUOUS memory locations
	-> Better for: Frequent READ/SEARCH operations (Ex: searching by index)

## LinkedList

	-> Internally implemented using a DOUBLY LINKED LIST (each node holds data + reference to previous node + reference to next node)
	-> Retrieval/Get operation is SLOW -> O(n), because we need to TRAVERSE from the beginning (or end) to reach the desired index
	-> Insertion/Deletion in the MIDDLE is FAST -> O(1) (once we have a reference to the node, we just update pointers, no shifting needed)
	-> Memory: Stores elements as separate Nodes scattered in memory, connected via references (extra memory overhead for storing prev/next references)
	-> Better for: Frequent INSERTION/DELETION operations (especially in middle of a list)
	-> LinkedList also implements "Deque" interface, so it can be used as a Queue or Stack as well

## Example (ArrayList - fast get)

```java
List<Integer> arrayList = new ArrayList<>();
arrayList.add(10);
arrayList.add(20);
arrayList.add(30);
System.out.println(arrayList.get(1)); //fast, O(1) -> direct index access -> 20
```

## Example (LinkedList - fast insert in middle)

```java
List<Integer> linkedList = new LinkedList<>();
linkedList.add(10);
linkedList.add(20);
linkedList.add(1, 15); //fast insertion, O(1) once node position found, just pointer update
```

## Quick Guidance:

		-> Use ArrayList when READ operations are MORE frequent than insert/delete operations (most common real-time use case)
		-> Use LinkedList when INSERT/DELETE operations (especially in middle) are MORE frequent than read operations

## Interview Answer (Short):

"ArrayList is backed by a dynamic array, giving fast O(1) retrieval but slow insertion/deletion in the middle since elements need to be shifted. LinkedList is backed by a doubly linked list, giving fast O(1) insertion/deletion (since it just updates pointers) but slow O(n) retrieval since it requires traversal from the start. In real-time projects, ArrayList is used more often because read operations are typically more frequent than insertions/deletions in the middle of a list."
