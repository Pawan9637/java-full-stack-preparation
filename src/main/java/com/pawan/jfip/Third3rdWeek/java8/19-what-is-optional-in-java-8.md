# 19) What is Optional in Java 8 ?

-> Optional<T> is a CONTAINER CLASS introduced in Java 8 (java.util.Optional), used to represent a VALUE that MAY OR MAY NOT be PRESENT

-> It is DESIGNED to be a BETTER alternative to RETURNING "null" from methods, helping AVOID NullPointerException (NPE) and making the POSSIBILITY of "no value" EXPLICIT in the METHOD SIGNATURE itself

Creating an Optional:

		Optional<String> empty = Optional.empty();              //creates an EMPTY Optional (no value)

		Optional<String> present = Optional.of("Hello");         //creates an Optional WITH a value (throws NPE if "Hello" were null)

		Optional<String> nullable = Optional.ofNullable(getValue());  //creates Optional that SAFELY handles a POTENTIALLY null value (if getValue() returns null, results in an EMPTY Optional, NO exception thrown)

Important Methods of Optional:

		isPresent()       -> returns true if a VALUE is present
		isEmpty()         -> returns true if NO value is present (Java 11+)
		get()              -> returns the value (THROWS "NoSuchElementException" if EMPTY - should be used CAREFULLY, only AFTER checking isPresent())
		orElse(default)   -> returns the value if PRESENT, OTHERWISE returns the GIVEN default value
		orElseGet(supplier) -> returns the value if PRESENT, OTHERWISE COMPUTES a default value LAZILY using a Supplier (more EFFICIENT than orElse() if computing the default is EXPENSIVE)
		orElseThrow()     -> returns the value if PRESENT, OTHERWISE THROWS a SPECIFIED exception
		ifPresent(consumer) -> EXECUTES the given Consumer ONLY IF a value is PRESENT
		map(function)     -> TRANSFORMS the value (IF present) using the given Function, returns a NEW Optional
		filter(predicate) -> returns the SAME Optional IF the value MATCHES the Predicate, OTHERWISE returns EMPTY Optional

Ex::

	Optional<User> userOptional = userRepository.findById(101);

	//OLD WAY (using null check) - RISKY, error-prone:
	User user = userRepository.findById(101);
	if (user != null) {
		System.out.println(user.getName());
	}

	//NEW WAY (using Optional) - SAFER, more EXPLICIT:
	userOptional.ifPresent(user -> System.out.println(user.getName()));

	//Providing a DEFAULT value if NOT present:
	User user = userOptional.orElse(new User("Guest"));

	//THROWING a CUSTOM exception if NOT present:
	User user = userOptional.orElseThrow(() -> new UserNotFoundException("User not found"));

	//CHAINING map() + orElse():
	String userName = userOptional.map(User::getName).orElse("Unknown User");

Interview Answer (Short):
"Optional is a container class introduced in Java 8 to represent a value that may or may not be present, designed as a better alternative to returning null from methods - it makes the possibility of 'no value' explicit in the method signature, encouraging callers to handle that case properly rather than risking a NullPointerException. We typically use methods like isPresent(), orElse(), orElseThrow(), ifPresent() and map() to work with Optional values safely, instead of writing explicit null checks everywhere."
