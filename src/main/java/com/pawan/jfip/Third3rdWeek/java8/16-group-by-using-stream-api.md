# 16) Group By using Stream API

-> Common real-time/interview coding scenario - group a List of objects based on SOME property, into a Map<groupingKey, List<Object>>

-> Achieved using Collectors.groupingBy()

Ex (Setup)::

	class Employee {
		String name;
		String department;
		double salary;
	}

	List<Employee> employees = Arrays.asList(
			new Employee("John", "IT", 50000),
			new Employee("Mike", "HR", 45000),
			new Employee("Sara", "IT", 60000),
			new Employee("Raj", "Finance", 55000),
			new Employee("Anu", "HR", 48000)
	);

1) Simple Group By (Group Employees by Department)::

	Map<String, List<Employee>> byDepartment = employees.stream()
			.collect(Collectors.groupingBy(Employee::getDepartment));

	//Result: { "IT": [John, Sara], "HR": [Mike, Anu], "Finance": [Raj] }

2) Group By + COUNT (Number of employees PER department)::

	Map<String, Long> countByDepartment = employees.stream()
			.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

	//Result: { "IT": 2, "HR": 2, "Finance": 1 }

3) Group By + Extract ONLY Names (instead of FULL Employee objects)::

	Map<String, List<String>> namesByDepartment = employees.stream()
			.collect(Collectors.groupingBy(Employee::getDepartment,
					Collectors.mapping(Employee::getName, Collectors.toList())));

	//Result: { "IT": [John, Sara], "HR": [Mike, Anu], "Finance": [Raj] }

4) Group By + SUM of Salary PER department::

	Map<String, Double> totalSalaryByDepartment = employees.stream()
			.collect(Collectors.groupingBy(Employee::getDepartment,
					Collectors.summingDouble(Employee::getSalary)));

	//Result: { "IT": 110000.0, "HR": 93000.0, "Finance": 55000.0 }

5) Group By + AVERAGE Salary PER department::

	Map<String, Double> avgSalaryByDepartment = employees.stream()
			.collect(Collectors.groupingBy(Employee::getDepartment,
					Collectors.averagingDouble(Employee::getSalary)));

Interview Answer (Short):
"Group By using Stream API is achieved using Collectors.groupingBy(), which groups elements by a classifier function into a Map where the key is the grouping criteria and the value is a List of matching elements by default. We can combine it with a downstream Collector like Collectors.counting() to get counts per group, Collectors.mapping() to extract specific fields instead of full objects, or Collectors.summingDouble()/averagingDouble() to perform aggregations like sum or average per group - this is a very common real-time pattern for generating department-wise or category-wise reports."
