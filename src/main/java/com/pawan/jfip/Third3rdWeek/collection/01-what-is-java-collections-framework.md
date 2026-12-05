# 01) What is Java Collections Framework ?

-> Before Collections Framework, Java had Arrays to store group of objects

-> Arrays had several limitations:

		1) Fixed size (size cannot grow/shrink dynamically once declared)
		2) Can only store HOMOGENEOUS data efficiently (using Object[] for mixed types loses type safety benefits)
		3) No built-in utility methods for sorting, searching, inserting, deleting

-> To overcome these limitations, Java introduced "Collections Framework" (in Java 1.2)

=> Collections Framework is a unified architecture (set of Interfaces, Implementation classes, and Algorithms) used to STORE and 
MANIPULATE a GROUP of objects efficiently

-> It provides:

		1) Interfaces  -> Collection, List, Set, Map, Queue (define WHAT operations are supported)
		2) Implementation Classes -> ArrayList, LinkedList, HashSet, HashMap, TreeMap etc (provide HOW operations are implemented)
		3) Algorithms  -> static utility methods (in Collections class) like sort(), search(), reverse() etc

## Collections Framework Hierarchy (high level)

```
		Iterable
			|
		Collection  ------------------->  Map (separate hierarchy, NOT a Collection)
			|
	  -----------------
	  |       |        |
	 List    Set     Queue
	  |       |        |
ArrayList  HashSet  PriorityQueue
LinkedList LinkedHashSet
Vector     TreeSet
```

### Note: Map (HashMap, TreeMap, LinkedHashMap, Hashtable) does NOT extend Collection interface, it is a SEPARATE hierarchy, since Map stores Key-Value pairs, not just individual elements

## Why use Collections Framework instead of Arrays ?

		1) Dynamic Sizing -> grows/shrinks automatically as needed
		2) Ready-made Data Structures -> List, Set, Map, Queue for different use cases
		3) Built-in Algorithms -> sorting, searching, shuffling available out of the box
		4) Generics Support -> Type safety (Ex: List<String> ensures only Strings can be added)
		5) Interoperability -> all collection classes follow common interfaces, making code more flexible

## Interview Answer (Short):

"Java Collections Framework is a unified architecture consisting of Interfaces (List, Set, Map, Queue), Implementation classes (ArrayList, HashSet, HashMap etc) and Algorithms (sort, search) used to store and manipulate groups of objects efficiently. It was introduced to overcome the limitations of Arrays, like fixed size and lack of built-in utility methods, and provides dynamic sizing, type safety through Generics, and ready-made data structures for different use cases."
