# 07) What is Method Reference ?

-> Method Reference is a SHORTHAND notation for a Lambda Expression that simply CALLS an ALREADY EXISTING method

-> Used when the Lambda Expression's ENTIRE body is JUST a call to ONE existing method, Method Reference lets us SKIP writing the parameters explicitly

-> Syntax: ClassName::methodName  (using the "::" double-colon operator)

Types of Method References:

1) Reference to a STATIC method

		Syntax: ClassName::staticMethodName

		Ex::
			//Lambda:
			Function<String, Integer> parseLambda = str -> Integer.parseInt(str);

			//Method Reference (equivalent, shorter):
			Function<String, Integer> parseRef = Integer::parseInt;

2) Reference to an INSTANCE method of a PARTICULAR object

		Syntax: objectInstance::instanceMethodName

		Ex::
			String message = "Hello World";

			//Lambda:
			Supplier<Integer> lengthLambda = () -> message.length();

			//Method Reference:
			Supplier<Integer> lengthRef = message::length;

3) Reference to an INSTANCE method of an ARBITRARY object of a PARTICULAR type

		Syntax: ClassName::instanceMethodName

		Ex::
			//Lambda:
			Function<String, Integer> lengthLambda = str -> str.length();

			//Method Reference:
			Function<String, Integer> lengthRef = String::length;
			//Here, the FIRST parameter passed becomes the object on which the method is called

4) Reference to a CONSTRUCTOR

		Syntax: ClassName::new

		Ex::
			//Lambda:
			Supplier<List<String>> listLambda = () -> new ArrayList<>();

			//Method Reference:
			Supplier<List<String>> listRef = ArrayList::new;

Real-time Example (commonly used with Stream API)::

	List<String> names = Arrays.asList("john", "mike", "sara");

	//Using Lambda:
	names.forEach(name -> System.out.println(name));

	//Using Method Reference (cleaner):
	names.forEach(System.out::println);

Interview Answer (Short):
"Method Reference is a shorthand notation for a Lambda Expression whose entire job is to call an already existing method, using the '::' operator instead of writing out the lambda explicitly. There are four types - reference to a static method (ClassName::staticMethod), reference to an instance method of a specific object (object::method), reference to an instance method of an arbitrary object of a particular type (ClassName::method), and reference to a constructor (ClassName::new) - all of which make code more concise when the lambda body is just a direct method call."
