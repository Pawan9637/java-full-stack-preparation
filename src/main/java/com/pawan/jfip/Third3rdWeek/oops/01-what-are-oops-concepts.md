# 01) What are OOPs Concepts ?

-> OOPs stands for Object Oriented Programming System/Paradigm

-> It is a programming approach where we design our application around "Objects" (real-world entities) instead of just functions/procedures

-> Java is an Object Oriented Programming Language, and it is built on top of 4 main OOPs Concepts (Pillars of OOPs):

		1) Encapsulation
		2) Abstraction
		3) Inheritance
		4) Polymorphism

-> Along with these 4 main pillars, OOPs also involves the following fundamental building blocks:

		1) Class    -> blueprint/template for creating objects
		2) Object   -> instance of a class (real entity with state & behavior)

## Example

```java
class Student {       //Class = blueprint

	String name;       //state/properties
	int age;

	void study() {     //behavior
		System.out.println(name + " is studying");
	}
}

Student s1 = new Student();  //Object = instance of class
```

## Why do we use OOPs ? (Advantages)

		1) Code Reusability       -> using Inheritance, we can reuse existing code instead of rewriting it
		2) Modularity             -> application is divided into smaller objects/classes, easier to manage
		3) Data Hiding & Security -> using Encapsulation, we protect data from unauthorized access
		4) Flexibility & Extensibility -> using Polymorphism, code can work with different object types without modification
		5) Easy Maintenance       -> changes in one class don't usually affect other unrelated classes (loose coupling)
		6) Real World Mapping     -> OOPs makes it easier to model real-world entities and relationships in code

## Interview Answer (Short):

"OOPs is a programming paradigm that organizes software design around objects rather than functions and logic, built on 4 main pillars - Encapsulation, Abstraction, Inheritance and Polymorphism. It helps achieve code reusability, modularity, data hiding, and flexibility, which makes applications easier to maintain, extend and map to real-world entities."
