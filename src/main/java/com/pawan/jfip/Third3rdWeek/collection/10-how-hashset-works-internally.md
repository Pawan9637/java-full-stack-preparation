# 10) How HashSet works internally ?

-> HashSet is internally implemented using a HashMap instance

-> When we add an element to a HashSet, HashSet internally adds that element as a KEY in its internal HashMap, with a DUMMY constant value (called PRESENT) as the value

## Internal Working when we call set.add(element):

1) HashSet internally calls its internal HashMap's put() method:

		map.put(element, PRESENT);

		-> element becomes the KEY
		-> PRESENT (a static final Object) becomes the VALUE

2) HashMap's put() logic applies:

		-> Calculate hashCode() of the element
		-> Find the bucket index
		-> Check if an element with the same hashCode() and equals() already exists in that bucket

3) If the element is NOT already present -> HashMap adds the new entry (element, PRESENT) -> HashSet's add() returns true

4) If the element is ALREADY present (same hashCode() and equals() returns true) -> HashMap does NOT add a new entry, just updates the existing entry's value (which is still PRESENT) -> HashSet's add() returns false (element NOT added, since duplicates not allowed)

## When we call set.contains(element):

		-> HashSet internally calls its internal HashMap's containsKey(element) method
		-> Returns true if the element exists as a key in the HashMap, false otherwise

## When we call set.remove(element):

		-> HashSet internally calls its internal HashMap's remove(element) method
		-> Removes the entry where element is the key

## Example

```java
Set<String> names = new HashSet<>();
names.add("John");   //internally: map.put("John", PRESENT);
names.add("John");   //internally: map.put("John", PRESENT); -> returns false, duplicate not added
System.out.println(names.contains("John")); //internally: map.containsKey("John") -> true
```

## Interview Answer (Short):

"HashSet is internally implemented using a HashMap, where each element added to the HashSet is stored as a key in the HashMap with a dummy constant value. When we add an element, HashSet delegates to HashMap's put() method, and if the element already exists (based on hashCode() and equals()), the put() operation doesn't add a new entry, ensuring uniqueness. All HashSet operations like contains() and remove() are internally delegated to the corresponding HashMap operations."
