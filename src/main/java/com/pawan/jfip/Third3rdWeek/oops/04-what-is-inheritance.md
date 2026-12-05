# 04) What is Inheritance ?

-> Inheritance is the mechanism by which ONE class (Child/Subclass) acquires the properties (fields) and behaviors (methods) of ANOTHER class (Parent/Superclass)

-> Achieved in Java using "extends" keyword (for classes) and "implements" keyword (for interfaces)

-> Main purpose: CODE REUSABILITY - we don't need to rewrite the same code again in multiple classes

## Example

```java
class Animal {                    //Parent/Superclass

	void eat() {
		System.out.println("Animal is eating");
	}
}

class Dog extends Animal {        //Child/Subclass - inherits eat() method

	void bark() {
		System.out.println("Dog is barking");
	}
}

Dog d = new Dog();
d.eat();   //inherited from Animal class
d.bark();  //Dog's own method
```

## Types of Inheritance in Java:

### 1) Single Inheritance

		-> One class extends ONE parent class

		Example:: class Dog extends Animal { }

### 2) Multilevel Inheritance

		-> A chain of inheritance (Class C extends Class B, Class B extends Class A)

		Example:: class Puppy extends Dog { }   //Dog extends Animal, Puppy extends Dog

### 3) Hierarchical Inheritance

		-> Multiple classes extend the SAME parent class

		Example:: class Dog extends Animal { },  class Cat extends Animal { }

### 4) Multiple Inheritance (NOT supported through classes in Java)

		-> A class CANNOT extend more than ONE class directly (Java doesn't support this for classes, to avoid "Diamond Problem" ambiguity)
		-> BUT, a class CAN implement MULTIPLE Interfaces - this is how Java achieves Multiple Inheritance (partially) through Interfaces

		Example:: class Test implements InterfaceA, InterfaceB { }

### Note: "Diamond Problem" -> If Class B and Class C both extend Class A and override the SAME method differently, and Class D extends BOTH B and C, then it becomes AMBIGUOUS which version of the method D should inherit. This is why Java doesn't allow multiple inheritance through classes

## Important Keywords related to Inheritance:

		super keyword -> used to refer to Parent class's variables/methods/constructor from Child class

## Example

```java
class Dog extends Animal {
	void eat() {
		super.eat();  //calling Parent class's eat() method
		System.out.println("Dog is eating specially");
	}
}
```

## Interview Answer (Short):

"Inheritance is a mechanism where one class (child) acquires the properties and behaviors of another class (parent), achieved using the 'extends' keyword, mainly for code reusability. Java supports Single, Multilevel and Hierarchical inheritance through classes, but does NOT support Multiple Inheritance through classes (to avoid the Diamond Problem) - though it achieves a form of Multiple Inheritance through Interfaces, since a class can implement multiple interfaces."
