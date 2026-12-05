# 11) Map Vs FlatMap

map()
	-> TRANSFORMS each element of the Stream into ANOTHER object (ONE-TO-ONE transformation)
	-> If the TRANSFORMATION itself produces a Stream/Collection PER element, map() will result in a "Stream of Streams" (NESTED structure) - which is usually NOT what we want

	Ex::
		List<String> names = Arrays.asList("John", "Mike");

		List<Integer> nameLengths = names.stream()
				.map(name -> name.length())  //ONE-TO-ONE: each String -> ONE Integer
				.collect(Collectors.toList());

		//Result: [4, 4]

flatMap()
	-> Used when EACH element ITSELF needs to be TRANSFORMED INTO a Stream/Collection, and we want to FLATTEN ALL those resulting Streams/Collections into a SINGLE, COMBINED Stream (ONE-TO-MANY transformation, FLATTENED)
	-> "Flattens" nested structures (Ex: List<List<String>>) into a SINGLE-LEVEL structure (Ex: List<String>)

	Ex (Problem WITHOUT flatMap, using map - results in NESTED Stream, NOT useful)::

		List<List<String>> listOfLists = Arrays.asList(
				Arrays.asList("A", "B"),
				Arrays.asList("C", "D")
		);

		//Using map() - results in Stream<Stream<String>> (NESTED, not flattened)
		listOfLists.stream()
				.map(innerList -> innerList.stream())  //each innerList -> a Stream, NESTED result
				...

	Ex (SOLUTION using flatMap - FLATTENS into a SINGLE combined Stream)::

		List<String> flatList = listOfLists.stream()
				.flatMap(innerList -> innerList.stream())  //FLATTENS all inner streams into ONE combined stream
				.collect(Collectors.toList());

		//Result: [A, B, C, D]  (single flat list, NOT nested)

Real-time Use Case Example (Common scenario)::

	//Scenario: Each Employee HAS a List of Skills, we want ALL UNIQUE skills across ALL employees

	class Employee {
		String name;
		List<String> skills;
	}

	List<String> allSkills = employeeList.stream()
			.flatMap(emp -> emp.getSkills().stream())  //flatten EACH employee's skill-list into ONE combined stream
			.distinct()
			.collect(Collectors.toList());

Quick Rule of Thumb:

		-> Use map(): when transformation is ONE-TO-ONE (each input element produces EXACTLY one output element)
		-> Use flatMap(): when transformation is ONE-TO-MANY, and the result is a Collection/Stream PER element, which needs to be FLATTENED into a SINGLE combined Stream

Interview Answer (Short):
"map() performs a one-to-one transformation, converting each Stream element into another object. flatMap() is used when each element itself transforms into a Stream or Collection, and we want to flatten all those nested Streams into a single combined Stream - it's commonly used when dealing with nested structures, like flattening a List of Lists into a single List, or collecting all skills across multiple Employee objects, each of which has its own list of skills, into one combined, distinct list."
