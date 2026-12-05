# 14) What is static Keyword ?

-> static keyword is used to make a member (variable, method, block, nested class) belong to the CLASS itself, rather than to individual OBJECTS/instances

-> static members are loaded into memory ONCE when the class is loaded (in Method Area), shared across ALL objects of that class

## 1) static Variable (Class Variable)

		-> Single copy is shared across ALL instances of the class
		-> Used for properties common to all objects (Ex: company name, counter)

## Example

```java
class Employee {
    static String companyName = "Ashok IT"; //shared across all Employee objects
    String empName; //separate copy for each object
}
```

## 2) static Method

		-> Belongs to class, can be called WITHOUT creating an object
		-> Can only access OTHER static members directly (cannot access instance/non-static members directly)

## Example

```java
class MathUtil {
    static int add(int a, int b) {
        return a + b;
    }
}

MathUtil.add(5, 10); //called directly using class name, no object needed
```

## 3) static Block

		-> Used to initialize static variables, executes ONCE when class is loaded into memory (before main method even runs)

## Example

```java
class Test {
    static {
        System.out.println("Static block executed");
    }
}
```

## 4) static Nested Class

		-> A nested class declared as static, can be instantiated WITHOUT needing an instance of outer class

### Note: We use ClassName.staticMember to access static members (though we CAN also access via object reference, it's not recommended/best practice)

## Interview Answer (Short):

"static keyword makes a member belong to the class rather than individual objects, so it's loaded once into memory and shared across all instances. We use it for static variables (shared data, single copy), static methods (utility methods callable without object creation), static blocks (one-time class-level initialization), and static nested classes (which don't need an outer class instance to be created)."
