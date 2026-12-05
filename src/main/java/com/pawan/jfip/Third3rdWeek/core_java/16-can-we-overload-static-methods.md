# 16) Can we Overload static methods ?

-> YES, static methods CAN be Overloaded

-> Overloading means having multiple methods with the SAME name but DIFFERENT parameters (different number of parameters, or different parameter types, or different order) WITHIN THE SAME CLASS

-> Overloading is resolved at COMPILE TIME based on method signature (number/type of arguments passed) - this is called "Static Binding" / "Compile Time Polymorphism"

-> Since static methods are also resolved at compile time, overloading works perfectly fine for them, no conflict

## Example

```java
class MathUtil {

    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }
}

MathUtil.add(5, 10);          //calls first method
MathUtil.add(5.5, 10.5);      //calls second method
MathUtil.add(5, 10, 15);      //calls third method
```

### Note: Overloading works for static methods, instance methods, and even constructors. It is purely based on method signature (compile time), unlike Overriding which is based on actual object type (runtime)

## Interview Answer (Short):

"Yes, static methods can be overloaded, since overloading is resolved at compile time based on the method signature (number, type, or order of parameters) - which is the same mechanism static methods already use. This is different from Overriding, which depends on runtime object type and therefore doesn't apply to static methods."
