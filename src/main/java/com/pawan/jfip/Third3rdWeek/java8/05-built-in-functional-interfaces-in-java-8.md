# 05) Built-in Functional Interfaces in Java 8

-> Java 8 introduced the "java.util.function" package, containing several GENERIC, REUSABLE Functional Interfaces, so we DON'T have to create our OWN custom Functional Interface for COMMON scenarios

-> The 4 MOST IMPORTANT/commonly used ones:

1) Predicate<T>

		-> Takes ONE input, returns a boolean (used for CONDITIONAL CHECKS/FILTERING)
		-> Method: boolean test(T t)

		Ex::
			Predicate<Integer> isEven = num -> num % 2 == 0;
			System.out.println(isEven.test(10));  //true

2) Function<T, R>

		-> Takes ONE input of type T, returns a RESULT of type R (used for TRANSFORMATION/MAPPING)
		-> Method: R apply(T t)

		Ex::
			Function<String, Integer> stringLength = str -> str.length();
			System.out.println(stringLength.apply("Hello"));  //5

3) Consumer<T>

		-> Takes ONE input, returns NOTHING (void) (used for PERFORMING AN ACTION, like printing/logging/saving)
		-> Method: void accept(T t)

		Ex::
			Consumer<String> printer = message -> System.out.println(message);
			printer.accept("Hello World");  //prints "Hello World"

4) Supplier<T>

		-> Takes NO input, RETURNS a value of type T (used for SUPPLYING/GENERATING a value, often LAZILY computed)
		-> Method: T get()

		Ex::
			Supplier<Double> randomValue = () -> Math.random();
			System.out.println(randomValue.get());  //prints a random double value

Other USEFUL Functional Interfaces (less commonly asked, but good to know):

		BiFunction<T, U, R>   -> takes TWO inputs (T, U), returns R           -> Ex: BiFunction<Integer,Integer,Integer> add = (a,b) -> a+b;
		BiPredicate<T, U>     -> takes TWO inputs, returns boolean
		BiConsumer<T, U>      -> takes TWO inputs, returns nothing
		UnaryOperator<T>      -> takes ONE input of type T, returns SAME type T  -> Ex: UnaryOperator<Integer> square = x -> x*x;
		BinaryOperator<T>     -> takes TWO inputs of SAME type T, returns SAME type T

Interview Answer (Short):
"Java 8's java.util.function package provides ready-made generic Functional Interfaces so we don't need to create custom ones for common scenarios. The 4 most important are Predicate (takes an input, returns boolean, used for filtering/conditions), Function (takes an input, transforms it into a result of a possibly different type), Consumer (takes an input, performs an action, returns nothing), and Supplier (takes no input, generates/returns a value). There are also variants like BiFunction, BiPredicate and UnaryOperator for two-argument or same-type scenarios."
