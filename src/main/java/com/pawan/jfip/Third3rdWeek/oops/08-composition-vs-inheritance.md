# 08) Composition Vs Inheritance

## Inheritance ("IS-A" relationship)

-> One class acquires properties/behavior of another class using "extends"
-> Represents an "IS-A" relationship (Ex: Dog IS-A Animal, Car IS-A Vehicle)
-> Creates TIGHT COUPLING between Parent and Child class (changes in Parent class can break Child class)
-> Only SINGLE Inheritance supported through classes in Java (one parent class only)
-> Inheritance EXPOSES Parent class's implementation details to Child class (less encapsulation)
-> Relationship is fixed at COMPILE TIME (cannot change parent class at runtime)

## Example

```java
class Car extends Vehicle {  //Car IS-A Vehicle
}
```

## Composition ("HAS-A" relationship)

-> One class contains a REFERENCE to another class as an instance variable, and uses/delegates to its functionality
-> Represents a "HAS-A" relationship (Ex: Car HAS-A Engine, House HAS-A Room)
-> Creates LOOSE COUPLING (classes communicate through well-defined interfaces/methods, internal implementation hidden)
-> Can compose with MULTIPLE different classes (no restriction like single inheritance)
-> Better Encapsulation - internal implementation of the composed class remains hidden
-> Relationship CAN be changed at RUNTIME (we can inject a different implementation dynamically)

## Example

```java
class Engine {
	void start() {
		System.out.println("Engine started");
	}
}

class Car {
	private Engine engine;   //Car HAS-A Engine (Composition)

	Car(Engine engine) {
		this.engine = engine;   //dependency injected, can be changed at runtime
	}

	void startCar() {
		engine.start();    //delegating to Engine's behavior
	}
}
```

## Why "Favour Composition over Inheritance" is a well known Design Principle ?

		1) Loose Coupling -> Composition leads to loosely coupled code (this is exactly why Spring Framework's Strategy Design Pattern approach favours Composition, as we already studied in our Spring Core notes)

		2) Flexibility -> We can change behavior at runtime by injecting a different object (Ex: changing Engine implementation from PetrolEngine to ElectricEngine without modifying Car class)

		3) Avoids Fragile Base Class Problem -> In Inheritance, if Parent class changes, it can unexpectedly break Child class behavior. Composition avoids this since classes interact only through well-defined methods/interfaces

		4) Avoids Multiple Inheritance issues -> Composition allows us to "compose" multiple behaviors from multiple classes, without facing the Diamond Problem that comes with multiple inheritance

		5) Better Testability -> We can easily inject MOCK objects in place of real dependencies for Unit Testing (this is also why Spring's Dependency Injection relies on Composition, not Inheritance)

### Note: This is the EXACT same principle we covered in Spring Core notes under "Strategy Design Pattern" - Rule #1 was "Favour Composition over Inheritance" - this OOPs concept is the foundation for why Spring IOC/DI works so well with loosely coupled classes

## Interview Answer (Short):

"Inheritance represents an 'IS-A' relationship and creates tight coupling between parent and child classes, fixed at compile time. Composition represents a 'HAS-A' relationship, where a class holds a reference to another class and delegates functionality to it, resulting in loose coupling and the ability to change behavior at runtime. This is why 'Favour Composition over Inheritance' is a well-known design principle - it's also the foundation behind how Spring Framework achieves loosely coupled, dependency-injected classes."
