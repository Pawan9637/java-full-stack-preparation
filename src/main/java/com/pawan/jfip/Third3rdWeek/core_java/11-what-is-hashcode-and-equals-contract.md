# 11) What is hashCode() and equals() Contract ?

-> hashCode() and equals() are both methods defined in Object class, and both can be overridden in our custom classes

-> hashCode() returns an integer value (hash code) used by hash-based collections (HashMap, HashSet, Hashtable) to determine the BUCKET location where an object should be stored

-> equals() is used to check logical equality between 2 objects

=> The "Contract" between hashCode() and equals() states:

## 1) If two objects are EQUAL (according to equals() method), then they MUST have the SAME hashCode()

		(Mandatory Rule)

## 2) If two objects have the SAME hashCode(), they are NOT necessarily equal (according to equals())

		(hashCode collision is allowed, equals() decides final equality)

## 3) If we override equals(), we MUST also override hashCode() (and vice versa) to maintain this contract

## Why is this contract important ? (Real example using HashMap)

-> HashMap internally uses hashCode() to decide WHICH bucket to store the key-value pair in, and then uses equals() to check for exact match within that bucket (in case of hashCode collisions)

-> If we override equals() WITHOUT overriding hashCode():

		-> Two "equal" objects (as per our equals() logic) might end up with DIFFERENT hashCodes
		-> HashMap will store them in DIFFERENT buckets, treating them as different keys
		-> This breaks HashMap/HashSet behavior (Ex: we add a key, but later searching for an "equal" key returns null because it landed in a different bucket)

## Example (Proper Override)

```java
public class Student {

    int id;
    String name;

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;

        Student other = (Student) obj;
        return this.id == other.id && this.name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
```

### Note: We generally use Objects.hash(field1, field2, ...) utility method to easily generate a consistent hashCode based on the same fields used in equals()

## Interview Answer (Short):

"The hashCode-equals contract states that if two objects are equal according to equals(), they must return the same hashCode(); however, two objects with the same hashCode() are not necessarily equal. If we override equals(), we must also override hashCode() to maintain this contract - otherwise, hash-based collections like HashMap and HashSet will behave incorrectly, since they use hashCode() to locate the bucket and equals() to confirm the exact match within that bucket."
