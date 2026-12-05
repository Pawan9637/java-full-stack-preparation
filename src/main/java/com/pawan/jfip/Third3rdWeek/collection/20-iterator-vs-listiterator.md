# 20) Iterator Vs ListIterator

## Iterator

	-> Universal interface for iterating over ANY Collection (List, Set, Map's keySet/values/entrySet)
	-> Allows only FORWARD traversal (one direction)
	-> Operations: hasNext(), next(), remove()
	-> Cannot modify the collection during iteration (except remove())
	-> Available for all Collection types

## ListIterator

	-> Specialized interface ONLY for List implementations (ArrayList, LinkedList, Vector)
	-> Allows BIDIRECTIONAL traversal (forward and backward)
	-> Additional operations: hasPrevious(), previous(), nextIndex(), previousIndex(), set(), add()
	-> Can modify the list during iteration (add, remove, set)
	-> Only available for List types

## Key Differences:

		1) Direction: Iterator (forward only) vs ListIterator (bidirectional)
		2) Modification: Iterator (only remove) vs ListIterator (add, remove, set)
		3) Collection types: Iterator (any Collection) vs ListIterator (only List)
		4) Index access: Iterator (none) vs ListIterator (nextIndex(), previousIndex())

## Example: Iterator

```java
List<String> list = Arrays.asList("A", "B", "C");
Iterator<String> iterator = list.iterator();

while (iterator.hasNext()) {
    String item = iterator.next();
    System.out.println(item);
    //iterator.remove(); //only modification allowed
}
```

## Example: ListIterator

```java
List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
ListIterator<String> listIterator = list.listIterator();

//Forward traversal
while (listIterator.hasNext()) {
    System.out.println(listIterator.next());
}

//Backward traversal
while (listIterator.hasPrevious()) {
    System.out.println(listIterator.previous());
}

//Modification during iteration
listIterator.add("D"); //add element
listIterator.set("E"); //replace current element
```

## When to use which:

		-> Use Iterator when:
				* Iterating over any Collection type (Set, Map keys/values, etc.)
                * Only need forward traversal
                * Simple iteration without modification

		-> Use ListIterator when:
				* Working specifically with Lists
				* Need bidirectional traversal
				* Need to modify the list during iteration (add, replace elements)

## Interview Answer (Short):

"Iterator is a universal interface for iterating over any Collection with forward-only traversal and only supports remove() operation. ListIterator is specific to List implementations and provides bidirectional traversal along with additional operations like add(), set(), and index access. Use Iterator for general-purpose iteration over any collection, and use ListIterator when you need to traverse a List in both directions or modify the List during iteration."
