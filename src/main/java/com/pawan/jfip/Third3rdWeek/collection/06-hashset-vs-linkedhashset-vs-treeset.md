# 06) HashSet Vs LinkedHashSet Vs TreeSet

## HashSet

	-> Implemented using a HashMap internally (stores elements as Keys, with a dummy constant value)
	-> Does NOT maintain any order (order is NOT predictable/guaranteed, based on hashCode)
	-> Fastest performance among the 3 -> O(1) for add/remove/contains operations
	-> Allows ONE null element
	-> Use when: order doesn't matter, only uniqueness and fast performance needed

## LinkedHashSet

	-> Extends HashSet, but internally maintains a DOUBLY LINKED LIST to preserve INSERTION ORDER
	-> Maintains the order in which elements were ADDED
	-> Slightly slower than HashSet (due to maintaining linked list for order), but still very efficient
	-> Allows ONE null element
	-> Use when: uniqueness needed AND insertion order needs to be preserved

## TreeSet

	-> Implemented using a RED-BLACK TREE (Self-Balancing Binary Search Tree) internally
	-> Maintains elements in SORTED order (Natural ordering by default, OR custom order using Comparator)
	-> Slower than HashSet/LinkedHashSet -> O(log n) for add/remove/contains operations
	-> Does NOT allow null elements (throws NullPointerException if added)
	-> Use when: uniqueness needed AND elements should be maintained in SORTED order

## Example

```java
Set<String> hashSet = new HashSet<>();
hashSet.add("Banana");
hashSet.add("Apple");
hashSet.add("Cherry");
System.out.println(hashSet);  //order NOT guaranteed, Ex: [Banana, Apple, Cherry] or any order

Set<String> linkedHashSet = new LinkedHashSet<>();
linkedHashSet.add("Banana");
linkedHashSet.add("Apple");
linkedHashSet.add("Cherry");
System.out.println(linkedHashSet);  //maintains insertion order -> [Banana, Apple, Cherry]

Set<String> treeSet = new TreeSet<>();
treeSet.add("Banana");
treeSet.add("Apple");
treeSet.add("Cherry");
System.out.println(treeSet);  //sorted order -> [Apple, Banana, Cherry]
```

## Interview Answer (Short):

"HashSet is internally backed by a HashMap and gives the fastest performance but doesn't guarantee any order. LinkedHashSet maintains insertion order using an additional internal linked list, with slightly lower performance than HashSet. TreeSet is backed by a Red-Black Tree and keeps elements sorted, but is the slowest of the three with O(log n) operations, and doesn't allow null elements. We choose based on whether we need raw performance (HashSet), insertion order (LinkedHashSet), or sorted order (TreeSet)."
