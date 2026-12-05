# 22) Deep Copy Vs Shallow Copy

## Shallow Copy

-> Creates a NEW object, but copies only the REFERENCES of any object-type fields (not the actual nested objects)
-> Primitive fields are copied by VALUE (independent copies)
-> Object-type fields are copied by REFERENCE (both original and copy point to the SAME nested object)
-> Changing the nested object through one copy AFFECTS the other copy too (since they share the same nested object)
-> Default behavior of Object class's clone() method
-> Faster and uses less memory (since nested objects aren't duplicated)

## Deep Copy

-> Creates a NEW object, AND also creates NEW copies of ALL nested/referenced objects (recursively, if needed)
-> Both primitive AND object-type fields become completely independent between original and copy
-> Changing the nested object in one copy does NOT affect the other copy
-> Requires manual implementation (override clone() and explicitly deep-clone each nested object), or using Serialization-based deep copy, or libraries (Ex: Apache Commons Lang's SerializationUtils)
-> Slower and uses more memory (since everything is duplicated)

## Example (Shallow Copy issue)

```java
class Address {
    String city;
}

class Student implements Cloneable {
    String name;
    Address address; //object reference field

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); //SHALLOW copy (default)
    }
}

Student s1 = new Student();
s1.name = "John";
s1.address = new Address();
s1.address.city = "Hyderabad";

Student s2 = (Student) s1.clone();

s2.address.city = "Bangalore"; //modifying through s2

System.out.println(s1.address.city); //prints "Bangalore" !! (s1 also affected, because address object is SHARED)
```

## Example (Deep Copy solution)

```java
@Override
public Object clone() throws CloneNotSupportedException {
    Student cloned = (Student) super.clone();
    cloned.address = new Address(); //create a NEW Address object
    cloned.address.city = this.address.city; //copy the value, not the reference
    return cloned;
}

//Now changing s2.address.city will NOT affect s1.address.city (independent objects)
```

## Interview Answer (Short):

"Shallow Copy creates a new object but shares the same nested object references with the original, so changes to nested objects affect both copies - this is the default behavior of Object's clone() method. Deep Copy creates a completely independent copy, including new copies of all nested objects, so changes in one copy don't affect the other. Deep Copy requires manual implementation by explicitly cloning each nested object field inside the overridden clone() method."
