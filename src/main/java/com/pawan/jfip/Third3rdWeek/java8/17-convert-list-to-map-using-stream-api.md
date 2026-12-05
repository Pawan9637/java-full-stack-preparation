# 17) Convert List to Map using Stream API

-> Common real-time/interview coding scenario - convert a List<Object> into a Map<Key, Value> for faster lookups

-> Achieved using Collectors.toMap()

Ex (Setup)::

	class Employee {
		int id;
		String name;
		double salary;
	}

	List<Employee> employees = Arrays.asList(
			new Employee(1, "John", 50000),
			new Employee(2, "Mike", 70000),
			new Employee(3, "Sara", 60000)
	);

1) Simple Conversion (Employee ID as Key, FULL Employee object as Value)::

	Map<Integer, Employee> employeeMap = employees.stream()
			.collect(Collectors.toMap(Employee::getId, employee -> employee));

	//OR using Function.identity() (cleaner way to say "employee -> employee"):
	Map<Integer, Employee> employeeMap2 = employees.stream()
			.collect(Collectors.toMap(Employee::getId, Function.identity()));

2) Employee ID as Key, ONLY Employee NAME as Value (instead of full object)::

	Map<Integer, String> idToNameMap = employees.stream()
			.collect(Collectors.toMap(Employee::getId, Employee::getName));

	//Result: { 1: "John", 2: "Mike", 3: "Sara" }

3) Handling DUPLICATE KEYS (IMPORTANT - common pitfall) ::

		-> If TWO elements in the List produce the SAME key, Collectors.toMap() will THROW "IllegalStateException: Duplicate key" by DEFAULT

		-> To HANDLE duplicates gracefully, we provide a THIRD argument -> a MERGE FUNCTION (decides what to do when a duplicate key is encountered)

	Ex (Keep the FIRST value encountered, IGNORE subsequent duplicates)::

		Map<String, Double> deptToSalaryMap = employees.stream()
				.collect(Collectors.toMap(
						Employee::getDepartment,
						Employee::getSalary,
						(existingValue, newValue) -> existingValue  //KEEP the FIRST value, ignore new ones
				));

	Ex (Keep the LATEST/MAX value when duplicate keys occur)::

		Map<String, Double> deptToMaxSalaryMap = employees.stream()
				.collect(Collectors.toMap(
						Employee::getDepartment,
						Employee::getSalary,
						(existing, replacement) -> Math.max(existing, replacement)  //KEEP the HIGHER value
				));

4) Specifying a SPECIFIC Map implementation (Ex: maintaining INSERTION order using LinkedHashMap, instead of DEFAULT HashMap)::

		Map<Integer, String> orderedMap = employees.stream()
				.collect(Collectors.toMap(
						Employee::getId,
						Employee::getName,
						(existing, replacement) -> existing,  //merge function (REQUIRED if specifying map type)
						LinkedHashMap::new                      //SPECIFY the Map implementation
				));

Interview Answer (Short):
"To convert a List to a Map using Stream API, we use Collectors.toMap(), providing a key-mapper function and a value-mapper function. A common pitfall is that if duplicate keys occur, toMap() throws an IllegalStateException by default - to handle this gracefully, we provide a third argument, a merge function, that decides what to do when a duplicate key is encountered, such as keeping the first value, the latest value, or the maximum value. We can also specify a fourth argument to control which Map implementation is used, like LinkedHashMap to preserve insertion order."
