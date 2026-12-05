# 02) What is Lambda Expression ?

-> Lambda Expression is a SHORT BLOCK OF CODE which takes IN PARAMETERS and RETURNS A VALUE (similar to an ANONYMOUS METHOD/FUNCTION, without needing a class or method name)

-> Lambda Expressions are used PRIMARILY to provide the IMPLEMENTATION of a FUNCTIONAL INTERFACE's single abstract method, in a CONCISE way

-> Syntax:

		(parameters) -> { body }

Ex (BEFORE Java 8 - using Anonymous Inner Class)::

	Runnable r = new Runnable() {
		@Override
		public void run() {
			System.out.println("Thread running");
		}
	};

Ex (AFTER Java 8 - using Lambda Expression, MUCH more concise)::

	Runnable r = () -> System.out.println("Thread running");

Ex (Lambda with PARAMETERS)::

	//BEFORE Java 8:
	Comparator<Integer> comparator = new Comparator<Integer>() {
		@Override
		public int compare(Integer a, Integer b) {
			return a - b;
		}
	};

	//AFTER Java 8 (Lambda):
	Comparator<Integer> comparator = (a, b) -> a - b;

Different Lambda Syntax Variations:

		() -> System.out.println("No parameters");

		(x) -> System.out.println(x);              //single parameter, parentheses optional: x -> System.out.println(x)

		(x, y) -> x + y;                            //multiple parameters, expression body (implicit return)

		(x, y) -> { return x + y; };                //multiple parameters, block body (explicit return needed)

		(int x, int y) -> x + y;                    //explicit parameter types (optional, usually inferred)

Why was Lambda Expression introduced ?

		1) Reduces BOILERPLATE CODE -> No need to write entire Anonymous Inner Class structure just to implement one method
		2) Enables FUNCTIONAL PROGRAMMING style in Java
		3) Makes code MORE READABLE and CONCISE
		4) Forms the FOUNDATION for Stream API (Stream operations like filter(), map() heavily rely on Lambda Expressions)

Interview Answer (Short):
"A Lambda Expression is a concise way to represent an anonymous function that provides the implementation of a Functional Interface's single abstract method, without the verbose syntax of an Anonymous Inner Class. It takes the form (parameters) -> { body }, and it significantly reduces boilerplate code while enabling functional programming style in Java - it's also the foundation that the entire Stream API is built upon."
