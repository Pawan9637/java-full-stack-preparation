# 03) List Vs Set Vs Map

## List

	-> Ordered Collection (maintains INSERTION ORDER)
	-> ALLOWS Duplicate elements
	-> Allows multiple null values
	-> Elements can be accessed using INDEX (position based access)
	-> Implementations: ArrayList, LinkedList, Vector

## Example

```java
List<String> names = new ArrayList<>();
names.add("John");
names.add("John");  //duplicate allowed
names.add(null);     //multiple nulls allowed
System.out.println(names.get(0)); //index based access -> "John"
```

## Set

	-> Does NOT allow Duplicate elements (only UNIQUE elements stored)
	-> Order depends on implementation (HashSet -> no guaranteed order, LinkedHashSet -> insertion order, TreeSet -> sorted order)
	-> Allows only ONE null value (in HashSet/LinkedHashSet; TreeSet doesn't allow null at all)
	-> No index-based access (cannot use get(index))
	-> Implementations: HashSet, LinkedHashSet, TreeSet

## Example

```java
Set<String> names = new HashSet<>();
names.add("John");
names.add("John");  //duplicate IGNORED, not added again
System.out.println(names.size()); //1
```

## Map

	-> Stores data as KEY-VALUE pairs (NOT part of Collection interface hierarchy, separate hierarchy)
	-> KEYS must be UNIQUE (duplicate key will OVERWRITE the existing value)
	-> VALUES can be duplicate
	-> Allows ONE null key (in HashMap) and multiple null values
	-> Implementations: HashMap, LinkedHashMap, TreeMap, Hashtable

## Example

```java
Map<Integer, String> employees = new HashMap<>();
employees.put(1, "John");
employees.put(1, "Mike");  //overwrites value for key 1
System.out.println(employees.get(1)); //"Mike"
```

## Quick Comparison (in prose):

		-> Use List when ORDER matters and DUPLICATES are allowed (Ex: list of orders placed by a customer)
		-> Use Set when UNIQUENESS matters and order is not critical (Ex: list of unique email addresses)
		-> Use Map when you need to store data as KEY-VALUE pairs for FAST LOOKUP by key (Ex: storing employee details with employee ID as key)

## Interview Answer (Short):

"List maintains insertion order and allows duplicate elements with index-based access. Set does not allow duplicates and doesn't support index-based access, with ordering behavior depending on the specific implementation. Map stores data as key-value pairs where keys must be unique, and it's a separate hierarchy from Collection, used for fast lookups based on a key."
