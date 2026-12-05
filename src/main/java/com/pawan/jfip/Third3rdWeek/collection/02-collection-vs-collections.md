# 02) Collection Vs Collections

## Collection (Interface)

	-> Collection is the ROOT INTERFACE of the Collections Framework (java.util.Collection)
	-> It defines the basic CONTRACT/methods that all collection classes (List, Set, Queue) must implement
	-> Common methods declared: add(), remove(), size(), isEmpty(), contains(), iterator() etc

## Example

```java
Collection<String> names = new ArrayList<>(); //ArrayList implements List, which extends Collection
names.add("John");
```

## Collections (Class)

	-> Collections is a UTILITY CLASS (java.util.Collections) that contains only STATIC methods
	-> These static methods operate ON Collection objects (Ex: sorting a List, finding max/min, making a Collection unmodifiable/synchronized)
	-> It is similar to how "Math" class provides utility methods for numbers, "Collections" class provides utility methods for Collection objects

### Common Collections class methods:

		Collections.sort(list)              -> sorts a List
		Collections.reverse(list)           -> reverses a List
		Collections.max(list)               -> finds maximum element
		Collections.min(list)               -> finds minimum element
		Collections.unmodifiableList(list)  -> returns a read-only view of the List
		Collections.synchronizedList(list)  -> returns a thread-safe version of the List
		Collections.emptyList()             -> returns an immutable empty List

## Example

```java
List<Integer> numbers = new ArrayList<>(Arrays.asList(5, 3, 8, 1));
Collections.sort(numbers);  //sorts the list: [1, 3, 5, 8]
```

## Interview Answer (Short):

"Collection is an interface that represents the root contract for all collection types (List, Set, Queue) and defines common methods like add(), remove(), size(). Collections is a utility class with static helper methods that operate on Collection objects, such as sort(), reverse(), max(), min(), and methods to make collections synchronized or unmodifiable - similar to how Math class provides utility methods for numbers."
