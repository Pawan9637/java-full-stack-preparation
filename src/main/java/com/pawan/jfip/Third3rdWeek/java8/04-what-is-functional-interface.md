# 04) What is Functional Interface ?

-> Functional Interface is an Interface that contains EXACTLY ONE ABSTRACT METHOD

-> Functional Interfaces act as the "TARGET TYPE" for Lambda Expressions (a Lambda Expression's signature must MATCH the single abstract method's signature of the Functional Interface it's being assigned to)

-> Functional Interfaces CAN have:

		1) MULTIPLE default methods (Java 8+)
		2) MULTIPLE static methods (Java 8+)
		3) But ONLY ONE abstract method (this is the MANDATORY rule)

-> Java provides "@FunctionalInterface" annotation (OPTIONAL, but RECOMMENDED) to mark an interface as a Functional Interface

		-> If we accidentally add a SECOND abstract method to an interface marked with @FunctionalInterface, the COMPILER will throw a COMPILE-TIME ERROR (catches mistakes early)

Ex (Custom Functional Interface)::

	@FunctionalInterface
	public interface Calculator {

		int calculate(int a, int b);  //single abstract method

		default void printInfo() {     //default method (allowed)
			System.out.println("This is a Calculator");
		}

		static Calculator getDefault() {  //static method (allowed)
			return (a, b) -> a + b;
		}
	}

	Calculator addition = (a, b) -> a + b;          //Lambda implementing the interface
	Calculator multiplication = (a, b) -> a * b;

	System.out.println(addition.calculate(5, 3));        //8
	System.out.println(multiplication.calculate(5, 3));   //15

Examples of BUILT-IN Functional Interfaces in Java (already existed even before Java 8):

		Runnable      -> void run()
		Comparator<T> -> int compare(T o1, T o2)
		Callable<T>   -> T call()

Note: Java 8 introduced a WHOLE NEW set of generic, reusable Functional Interfaces in "java.util.function" package (Predicate, Function, Consumer, Supplier etc) - we'll cover these in detail in the next question

Interview Answer (Short):
"A Functional Interface is an interface with exactly one abstract method, which acts as the target type for Lambda Expressions - the lambda's parameters and return type must match this single abstract method's signature. Functional Interfaces can have multiple default and static methods, but only one abstract method is allowed. We use the optional @FunctionalInterface annotation to let the compiler catch mistakes if a second abstract method is accidentally added."
