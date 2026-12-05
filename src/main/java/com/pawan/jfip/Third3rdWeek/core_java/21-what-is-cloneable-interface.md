# 21) What is Cloneable Interface ?

-> Cloneable is a Marker Interface (no methods) in java.lang package, used to indicate that a class ALLOWS its objects to be cloned (copied) using the clone() method

-> clone() method is defined in Object class, and by default it performs a SHALLOW COPY of the object

-> If a class does NOT implement Cloneable interface, calling clone() on its object will throw "CloneNotSupportedException"

## Example

```java
public class Student implements Cloneable {

    int id;
    String name;

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); //calls Object class's clone() method internally
    }
}

Student s1 = new Student();
s1.id = 1;
s1.name = "John";

Student s2 = (Student) s1.clone(); //creates a copy of s1

System.out.println(s1 == s2); //false (different objects)
System.out.println(s1.name.equals(s2.name)); //true (same data copied)
```

### Note: Default clone() implementation (from Object class) performs SHALLOW COPY - meaning for primitive fields, actual values are copied; but for OBJECT reference fields (Ex: another object as a field), only the REFERENCE is copied, NOT the actual referenced object. So changes to that nested object through one copy will reflect in the other copy too

-> To achieve DEEP COPY (copying nested objects completely, independently), we need to manually override clone() method and explicitly clone each object-type field as well

## Interview Answer (Short):

"Cloneable is a marker interface used to allow an object to be cloned using the clone() method, which is inherited from Object class. If a class doesn't implement Cloneable and we call clone() on it, it throws CloneNotSupportedException. By default, clone() performs a Shallow Copy - copying primitive values directly but only copying references for object fields, meaning nested objects are still shared between the original and the clone."
