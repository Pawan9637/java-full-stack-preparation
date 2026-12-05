# 12) What is hashCode() and equals() in Collections ?

## hashCode() method

	-> Returns an integer hash code value for the object
	-> Used by HashMap, HashSet, Hashtable to determine the BUCKET INDEX where the object should be stored
	-> The general contract: if two objects are equal (using equals()), they MUST have the same hashCode() value
	-> However, two objects with the SAME hashCode() value are NOT necessarily equal (they might be in the same bucket due to collision)

## equals() method

	-> Used to check if two objects are meaningfully equal
	-> Used by HashMap, HashSet, Hashtable to check if an object with the same value already exists in a bucket (during collision handling)
	-> The general contract: if two objects are equal, they MUST have the same hashCode() value

## Why both methods are important in HashMap/HashSet:

		1) hashCode() determines which bucket to look in (FAST - O(1) to find bucket)
		2) equals() checks if objects in that bucket are actually equal (SLOW - may need to traverse linked list in bucket)

## Example: Without proper hashCode() and equals() implementation

```java
class Student {
    private String name;
    private int rollNo;
    
    //No hashCode() and equals() overridden - uses Object's default implementations
}

Map<Student, String> map = new HashMap<>();
Student s1 = new Student("John", 101);
Student s2 = new Student("John", 101); //same logical data

map.put(s1, "Value");
System.out.println(map.get(s2)); //returns null, because s2 is considered a different key
```

## Example: With proper hashCode() and equals() implementation

```java
class Student {
    private String name;
    private int rollNo;
    
    @Override
    public int hashCode() {
        return Objects.hash(name, rollNo);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return rollNo == student.rollNo && Objects.equals(name, student.name);
    }
}

Map<Student, String> map = new HashMap<>();
Student s1 = new Student("John", 101);
Student s2 = new Student("John", 101); //same logical data

map.put(s1, "Value");
System.out.println(map.get(s2)); //returns "Value", because s2 is considered the same key
```

## Important Contract:

		1) If equals() returns true, hashCode() MUST return the same value for both objects
		2) If equals() returns false, hashCode() can return same or different values (but different is better for performance)
		3) If hashCode() returns same value, equals() may or may not return true (collision case)
		4) If hashCode() returns different values, equals() MUST return false (objects will be in different buckets)

## Interview Answer (Short):

"hashCode() is used to determine the bucket index for storing objects in HashMap/HashSet, while equals() is used to check if two objects are actually equal when they're in the same bucket. Both methods must follow the contract that if two objects are equal, they must have the same hashCode. Without proper implementation of both methods, custom objects won't work correctly as keys in HashMap or elements in HashSet, leading to duplicate entries or inability to retrieve existing values."
