# 11) Why HashMap allows only ONE null key ?

## Reason: HashMap uses hashCode() and equals() methods to determine bucket index and equality

-> When we call map.put(key, value), HashMap:

		1) Calls key.hashCode() to calculate hash and determine bucket index
		2) Uses equals() to check if a key with the same value already exists in that bucket

## Problem with null key:

		-> null.hashCode() would throw NullPointerException (cannot call method on null)
		-> null.equals() would also throw NullPointerException

## HashMap's Solution:

		-> HashMap has special handling for null key:

				1) If key is null, HashMap ALWAYS places it in bucket index 0 (hardcoded for null keys)
				2) For equality comparison with null key, HashMap uses == (reference equality) instead of equals()

## Why only ONE null key ?

		-> Since all null keys would be placed in the SAME bucket (index 0), and HashMap maintains uniqueness of keys
		-> If we try to put a second null key, HashMap will find that a null key already exists in bucket 0 and will just UPDATE its value (not add a new entry)
		-> This ensures that there can be at most ONE null key in the HashMap

## Example

```java
Map<String, String> map = new HashMap<>();
map.put(null, "value1"); //places null key in bucket 0
map.put(null, "value2"); //finds existing null key in bucket 0, updates value to "value2"
System.out.println(map.size()); //1 (only one null key entry)
System.out.println(map.get(null)); //"value2"
```

## Note: HashMap allows multiple null values because values don't affect uniqueness or bucket placement - only keys matter for HashMap's internal structure

## Interview Answer (Short):

"HashMap allows only one null key because it uses a special handling mechanism - null keys are always placed in bucket index 0, and since HashMap maintains key uniqueness, any subsequent null key would just update the existing null key's value rather than creating a new entry. Multiple null values are allowed because values don't affect the internal hashing or uniqueness logic - only keys determine bucket placement and uniqueness."
