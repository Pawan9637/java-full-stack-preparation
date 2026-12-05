# 12) Filter Vs Map

filter()
	-> Used to SELECT/INCLUDE elements based on a CONDITION (returns a Stream containing ONLY the elements that SATISFY the given Predicate)
	-> Takes a Predicate<T> as argument -> boolean test(T t)
	-> Does NOT change/transform the elements themselves -> just DECIDES WHICH elements to KEEP
	-> The NUMBER of elements in the resulting Stream is LESS THAN OR EQUAL TO the original Stream (some elements may be EXCLUDED)

	Ex::
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

		List<Integer> evenNumbers = numbers.stream()
				.filter(num -> num % 2 == 0)  //KEEPS only elements where condition is TRUE
				.collect(Collectors.toList());

		//Result: [2, 4, 6]  -> SAME values, just FEWER elements

map()
	-> Used to TRANSFORM each element into a (possibly DIFFERENT) object/value
	-> Takes a Function<T, R> as argument -> R apply(T t)
	-> CHANGES the elements themselves (converts EACH element into something else)
	-> The NUMBER of elements in the resulting Stream REMAINS THE SAME as the original Stream (ONE-TO-ONE transformation, just the VALUES/TYPE may CHANGE)

	Ex::
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

		List<Integer> squaredNumbers = numbers.stream()
				.map(num -> num * num)  //TRANSFORMS every element
				.collect(Collectors.toList());

		//Result: [1, 4, 9, 16, 25, 36]  -> SAME count of elements, but DIFFERENT (transformed) values

Combining filter() and map() together (VERY common real-time pattern)::

	List<String> highPaidEmployeeNames = employeeList.stream()
			.filter(emp -> emp.getSalary() > 50000)   //STEP 1: KEEP only high-paid employees
			.map(Employee::getName)                    //STEP 2: TRANSFORM remaining employees into JUST their names
			.collect(Collectors.toList());

Quick Distinction Summary:

		-> filter()  -> "WHICH elements should I KEEP?" -> reduces COUNT possibly, SAME type/value
		-> map()     -> "WHAT should each element BECOME?" -> SAME count, possibly DIFFERENT type/value

Interview Answer (Short):
"filter() is used to select elements based on a condition (Predicate), keeping only elements that satisfy it, so the resulting Stream may have fewer elements but the values themselves remain unchanged. map() is used to transform each element into a different value or type using a Function, so the count of elements stays the same, but the actual values/type can change. In real-time, they're commonly chained together - first filtering to keep only relevant elements, then mapping to extract or transform the data we actually need from those remaining elements."
