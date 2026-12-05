# 09) What is Stream API ?

-> Stream API (introduced in Java 8, available in "java.util.stream" package) is used to PROCESS COLLECTIONS of OBJECTS in a FUNCTIONAL, DECLARATIVE style

-> Before Java 8, processing a Collection (Ex: filtering, transforming, summing values) required WRITING explicit FOR LOOPS, manually managing iteration logic, temporary variables, etc (IMPERATIVE style - "HOW to do it")

-> Stream API allows us to express WHAT we want to do, rather than HOW to do it (DECLARATIVE style) - similar to how SQL queries work ("SELECT what I need", not "loop through every row manually")

Ex (BEFORE Java 8 - Imperative style)::

	List<Employee> employees = getEmployees();
	List<String> highPaidNames = new ArrayList<>();

	for (Employee emp : employees) {
		if (emp.getSalary() > 50000) {
			highPaidNames.add(emp.getName());
		}
	}

Ex (AFTER Java 8 - Declarative style using Stream API)::

	List<String> highPaidNames = employees.stream()
			.filter(emp -> emp.getSalary() > 50000)
			.map(Employee::getName)
			.collect(Collectors.toList());

Important Characteristics of Stream:

		1) Stream does NOT STORE data -> it's a PIPELINE that PROCESSES data FROM a source (Collection, Array, I/O channel)

		2) Stream is NOT a Data Structure -> it doesn't MODIFY the original source Collection (operations return a NEW result, original Collection stays UNCHANGED)

		3) Stream operations CAN be CHAINED together (this is called a "Stream Pipeline")

		4) Streams support LAZY EVALUATION -> Intermediate operations (filter, map) are NOT executed until a TERMINAL operation (collect, forEach, count) is invoked

		5) Stream can be CONSUMED ONLY ONCE -> once a TERMINAL operation is called, that Stream CANNOT be reused again (trying to reuse throws "IllegalStateException")

		6) Streams support PARALLEL processing easily (using parallelStream())

How to CREATE a Stream:

		List<String> list = Arrays.asList("A", "B", "C");
		Stream<String> stream1 = list.stream();              //from a Collection

		Stream<Integer> stream2 = Stream.of(1, 2, 3, 4);      //from individual values

		int[] array = {1, 2, 3};
		IntStream stream3 = Arrays.stream(array);             //from an Array

Interview Answer (Short):
"Stream API, introduced in Java 8, is used to process collections of objects in a functional, declarative style - expressing WHAT we want to do (filter, transform, collect) rather than HOW to do it with explicit loops. Streams don't store data themselves and don't modify the original source collection; they support lazy evaluation where intermediate operations only execute when a terminal operation is invoked, and a stream can only be consumed once before it needs to be recreated."
