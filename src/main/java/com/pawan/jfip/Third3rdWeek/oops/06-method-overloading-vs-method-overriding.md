# 06) Method Overloading Vs Method Overriding

## Method Overloading

-> Multiple methods with SAME name but DIFFERENT parameters (number, type, or order) WITHIN THE SAME CLASS
-> Achieves Compile Time Polymorphism (Static Binding)
-> Resolved at COMPILE TIME, based on method signature
-> Return type CAN be different or same (not used for differentiating overloaded methods)
-> Doesn't require Inheritance (happens within same class)
-> Access Modifier can be anything (no restriction)

## Example

```java
class Calculator {
	int add(int a, int b) { return a + b; }
	double add(double a, double b) { return a + b; }
	int add(int a, int b, int c) { return a + b + c; }
}
```

## Method Overriding

-> Child class provides its OWN implementation for a method ALREADY DEFINED in Parent class (SAME method name, SAME parameters, SAME return type)
-> Achieves Runtime Polymorphism (Dynamic Binding)
-> Resolved at RUNTIME, based on actual object type
-> Return type MUST be same OR a covariant type (subtype) of parent's return type
-> REQUIRES Inheritance (must be between Parent-Child classes)
-> Access Modifier of overridden method CANNOT be more restrictive than parent's method (Ex: cannot override 'public' method as 'private')
-> Method being overridden cannot be 'final', 'static', or 'private' in parent class

## Example

```java
class Animal {
	void makeSound() {
		System.out.println("Animal makes a sound");
	}
}

class Dog extends Animal {
	@Override
	void makeSound() {                       //SAME signature, different implementation
		System.out.println("Dog barks");
	}
}
```

### Note: @Override annotation is OPTIONAL but RECOMMENDED while overriding - it helps compiler catch mistakes (Ex: if we accidentally change method signature, compiler will throw error instead of silently treating it as a NEW overloaded method)

## Interview Answer (Short):

"Method Overloading is having multiple methods with the same name but different parameters within the same class, resolved at compile time (Compile Time Polymorphism). Method Overriding is when a child class redefines a parent class method with the exact same signature, resolved at runtime based on the actual object type (Runtime Polymorphism), and it requires an inheritance relationship between parent and child classes, unlike overloading."
