# 10) Difference between equals() and == (double equals)

## == (Double Equals) Operator

-> Used to compare REFERENCES (memory addresses) for Objects
-> Used to compare ACTUAL VALUES for primitive data types (int, char, boolean etc)
-> Checks if both references point to the SAME object in memory

## Example (primitives)

```java
int a = 10;
int b = 10;
System.out.println(a == b); //true (value comparison)
```

## Example (objects)

```java
String s1 = new String("Hello");
String s2 = new String("Hello");
System.out.println(s1 == s2); //false (different objects, different memory addresses)
```

## equals() Method

-> Used to compare CONTENT/VALUE of two objects (logical equality)
-> Default implementation (in Object class) compares references only (same as ==), UNLESS the class OVERRIDES equals() method to provide content-based comparison
-> String class has overridden equals() to compare actual character content

## Example

```java
String s1 = new String("Hello");
String s2 = new String("Hello");
System.out.println(s1.equals(s2)); //true (content comparison, overridden equals())
```

### Note: For custom classes (Ex: our own Student class), if we don't override equals(), it will use Object class's default equals() which just compares references (same as ==)

## Example

```java
class Student {
    int id;
}

Student s1 = new Student();
Student s2 = new Student();

s1.equals(s2); //false (default Object.equals() behaves like ==, different objects)
```

-> If we want content-based comparison for custom classes, we need to OVERRIDE equals() method ourselves

## Interview Answer (Short):

"== compares references (memory addresses) for objects and actual values for primitives. equals() is a method used for content/logical comparison of objects, but its default implementation in the Object class behaves just like ==, unless the class overrides it - like String class does, to compare actual character content instead of references."
