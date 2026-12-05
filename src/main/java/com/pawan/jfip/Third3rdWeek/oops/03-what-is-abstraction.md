# 03) What is Abstraction ?

-> Abstraction means HIDING the internal IMPLEMENTATION DETAILS and showing only the ESSENTIAL/RELEVANT FEATURES (functionality) to the user

-> Focus is on "WHAT an object does" rather than "HOW it does it"

-> Achieved in Java using:

		1) Abstract Class (partial abstraction - 0 to 100%)
		2) Interface (full abstraction - traditionally 100%, though Java 8+ allows default/static methods too)

## Example (Real-world analogy)

		-> When we drive a Car, we just use the steering wheel, accelerator, brake (WHAT the car does)
		-> We don't need to know HOW the engine internally converts fuel into motion (internal implementation is HIDDEN)

## Example (Abstract Class)

```java
abstract class Shape {

	abstract double calculateArea(); //abstract method - WHAT to do, no implementation

	void display() {                  //normal method - can have implementation
		System.out.println("This is a shape");
	}
}

class Circle extends Shape {

	double radius;

	Circle(double radius) {
		this.radius = radius;
	}

	@Override
	double calculateArea() {           //HOW it's calculated - implementation provided here
		return Math.PI * radius * radius;
	}
}

Shape s = new Circle(5);
System.out.println(s.calculateArea()); //user just calls the method, doesn't need to know HOW it's calculated internally
```

## Example (Interface)

```java
interface PaymentService {
	void makePayment(double amount); //WHAT needs to be done, no implementation
}

class CreditCardPayment implements PaymentService {

	@Override
	public void makePayment(double amount) {       //HOW it's actually done
		System.out.println("Paid " + amount + " using Credit Card");
	}
}
```

## Why is Abstraction important ?

		1) Reduces Complexity -> user only deals with essential features, not overwhelmed by internal complexity

		2) Improves Security -> internal implementation logic is hidden, not exposed unnecessarily

		3) Increases Flexibility -> implementation can change anytime without affecting the code that uses the abstraction (as long as the contract/method signature stays same)

		4) Achieves Loose Coupling -> code depends on WHAT (abstraction) rather than HOW (concrete implementation)

## Interview Answer (Short):

"Abstraction means hiding the internal implementation details and exposing only the essential functionality to the user - focusing on WHAT an object does rather than HOW it does it. In Java, we achieve Abstraction using Abstract classes and Interfaces, which define WHAT needs to be done through abstract method declarations, while the actual implementation (HOW) is provided by the concrete subclasses."
