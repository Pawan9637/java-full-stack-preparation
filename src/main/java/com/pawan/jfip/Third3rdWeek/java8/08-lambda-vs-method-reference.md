# 08) Lambda Vs Method Reference

Lambda Expression
	-> Used to write a CUSTOM block of logic/behavior (any arbitrary code)
	-> CAN contain multiple statements, conditional logic, loops etc (inside a block body)
	-> More VERBOSE when the logic is JUST calling an existing method
	-> Syntax: (parameters) -> { body }

	Ex::
		Function<Integer, Integer> square = x -> x * x;  //custom logic, not just calling an existing method

Method Reference
	-> Used ONLY when the ENTIRE logic is JUST a call to an ALREADY EXISTING method (no additional logic possible)
	-> CANNOT contain custom/additional logic - it's PURELY a reference to an existing method
	-> More CONCISE than Lambda for this specific "just calling a method" use case
	-> Syntax: ClassName::methodName

	Ex::
		Function<String, Integer> length = String::length;  //just calling an existing method, no custom logic

When to use WHICH ?

		-> Use Method Reference: when the Lambda body is JUST "x -> someExistingMethod(x)" pattern (i.e., directly delegating to an existing method without any extra logic)

		-> Use Lambda Expression: when we need CUSTOM logic, multiple statements, or ANY processing BEYOND simply calling one existing method

Ex (Side by side comparison)::

	List<String> names = Arrays.asList("John", "Mike", "Sara");

	//Lambda - custom logic (converting to uppercase AND adding prefix)
	names.forEach(name -> System.out.println("Name: " + name.toUpperCase()));

	//Method Reference - ONLY works for direct, simple delegation
	names.forEach(System.out::println);  //just printing, no extra logic possible here

Note: Method Reference is essentially "SYNTACTIC SUGAR" over Lambda Expression for this SPECIFIC common case - functionally, BOTH compile down to SIMILAR bytecode (using invokedynamic), the difference is PURELY about code CONCISENESS/READABILITY, not about ANY underlying functional difference

Interview Answer (Short):
"Lambda Expression is used for writing custom logic of any complexity, including multiple statements and conditional logic. Method Reference is a more concise, shorthand alternative used specifically when the lambda's entire job is to just call an already existing method with no extra processing - it's essentially syntactic sugar over Lambda Expression for that specific common pattern, improving readability without adding any new functional capability."
