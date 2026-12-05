# 15) Can we Override static methods ?

-> NO, static methods CANNOT be truly overridden in Java

-> Why ? -> Overriding works based on Runtime Polymorphism (Dynamic Method Dispatch), which depends on the OBJECT's actual type at runtime

-> static methods are NOT associated with objects, they are associated with the CLASS itself, and they are resolved at COMPILE TIME (based on reference type), not runtime

-> If we define a static method with the SAME signature in both Parent and Child class, it is NOT Overriding, it is called "Method Hiding"

## Example

```java
class Parent {
    static void display() {
        System.out.println("Parent static method");
    }
}

class Child extends Parent {
    static void display() {
        System.out.println("Child static method");
    }
}

Parent p = new Child();
p.display(); //prints "Parent static method" (NOT "Child static method")
```

//This proves it's NOT overriding (if it were overriding, runtime polymorphism would call Child's method)
//Since static methods resolve based on REFERENCE TYPE (Parent) at compile time, Parent's method is called

### Note: This concept is called "Method Hiding" not "Method Overriding" - the Child class's static method HIDES the Parent class's static method, but doesn't override it polymorphically

## Interview Answer (Short):

"No, static methods cannot be overridden because overriding depends on runtime polymorphism, which works based on the object's actual type at runtime - but static methods are resolved at compile time based on the reference type, not the object type. If a child class defines a static method with the same signature as the parent, it's called Method Hiding, not Overriding."
