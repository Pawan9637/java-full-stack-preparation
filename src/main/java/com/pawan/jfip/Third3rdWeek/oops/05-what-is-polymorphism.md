# 05) What is Polymorphism ?

-> Polymorphism means "ONE NAME, MANY FORMS" (poly = many, morphism = forms)

-> It means the SAME method/operation can behave DIFFERENTLY based on the OBJECT or PARAMETERS involved

-> Java supports 2 types of Polymorphism:

## 1) Compile Time Polymorphism (Static Binding) -> achieved using METHOD OVERLOADING

		-> Method call is resolved at COMPILE TIME, based on method signature (number/type of parameters)

## Example

```java
class Calculator {
	int add(int a, int b) {
		return a + b;
	}

	double add(double a, double b) {
		return a + b;
	}
}

//At compile time, JVM decides WHICH add() method to call, based on parameter types passed
```

## 2) Runtime Polymorphism (Dynamic Binding) -> achieved using METHOD OVERRIDING

		-> Method call is resolved at RUNTIME, based on the ACTUAL OBJECT TYPE (not reference type)
		-> Also called "Dynamic Method Dispatch"

## Example

```java
class Animal {
	void makeSound() {
		System.out.println("Animal makes a sound");
	}
}

class Dog extends Animal {
	@Override
	void makeSound() {
		System.out.println("Dog barks");
	}
}

Animal a = new Dog();   //Reference type: Animal, Object type: Dog
a.makeSound();           //prints "Dog barks" - decided at RUNTIME based on actual object (Dog)
```

## Real World Example of Polymorphism:

		-> A person can behave differently in different roles: as a Student in college, as a Son/Daughter at home, as an Employee at office - SAME person, DIFFERENT behaviors based on context

		-> In code: A "Shape" reference can point to a Circle, Square, or Triangle object, and calling shape.calculateArea() will execute the SPECIFIC implementation based on the actual object, even though we're calling through the same "Shape" reference type

## Interview Answer (Short):

"Polymorphism means one method/operation can take many forms depending on the object or parameters involved. Java supports Compile-Time Polymorphism through Method Overloading (resolved at compile time based on method signature) and Runtime Polymorphism through Method Overriding (resolved at runtime based on the actual object type, also called Dynamic Method Dispatch) - which allows the same reference type to behave differently depending on which actual object it points to."
