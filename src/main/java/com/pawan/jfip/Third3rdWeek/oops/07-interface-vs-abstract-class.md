# 07) Interface Vs Abstract Class

## Abstract Class

-> Declared using "abstract" keyword
-> CAN have both abstract methods (no body) AND concrete methods (with body)
-> CAN have instance variables (with any access modifier - private, protected, public)
-> CAN have Constructors (called when subclass object is created, via super())
-> A class can extend ONLY ONE abstract class (Single Inheritance only)
-> Used when classes share a COMMON BASE with SOME common implementation/behavior
-> Can have static methods, final methods
-> Use "extends" keyword to inherit

## Example

```java
abstract class Vehicle {

	String brand;          //instance variable allowed

	Vehicle(String brand) {  //constructor allowed
		this.brand = brand;
	}

	abstract void start();   //abstract method (no implementation)

	void displayBrand() {     //concrete method (with implementation)
		System.out.println("Brand: " + brand);
	}
}
```

## Interface

-> Declared using "interface" keyword
-> Traditionally, ALL methods were abstract by default (before Java 8)
-> From Java 8 onwards, Interface CAN have: default methods, static methods (with implementation)
-> From Java 9 onwards, Interface CAN also have: private methods
-> Variables are implicitly "public static final" (constants only, cannot have regular instance variables)
-> CANNOT have Constructors
-> A class CAN implement MULTIPLE Interfaces (achieves Multiple Inheritance)
-> Used when classes are UNRELATED but need to follow the SAME CONTRACT/behavior
-> Use "implements" keyword (for classes) or "extends" (for interface extending another interface)

## Example

```java
interface Payable {

	double TAX_RATE = 0.18;     //implicitly public static final

	void makePayment(double amount);    //abstract method (implicitly public abstract)

	default void printReceipt() {        //default method (Java 8+, has implementation)
		System.out.println("Receipt printed");
	}

	static void supportInfo() {           //static method (Java 8+, has implementation)
		System.out.println("Contact support@xyz.com");
	}
}
```

## When to use Abstract Class vs Interface ? (Real-time guidance)

		-> Use Abstract Class: when classes are CLOSELY RELATED and share COMMON CODE/STATE (Ex: Car, Bike, Truck all extending Vehicle, sharing common fields like brand, model)

		-> Use Interface: when UNRELATED classes need to follow the SAME CONTRACT/capability (Ex: Bird and Airplane are unrelated, but both can implement "Flyable" interface)

		-> Since Java 8 (default methods), the gap between Interface and Abstract class has REDUCED significantly, but key difference remains: Interface still cannot have instance state (regular variables) and cannot have constructors, while Abstract class can

## Interview Answer (Short):

"Abstract class can have both abstract and concrete methods, instance variables, and constructors, but a class can extend only ONE abstract class. Interface, traditionally fully abstract, can now have default and static methods since Java 8, but its variables are always public-static-final constants and it cannot have constructors or regular instance state - however a class CAN implement multiple interfaces, achieving multiple inheritance. We use Abstract class for closely related classes sharing common code, and Interface for unrelated classes that need to follow a common contract."
