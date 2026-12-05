# 15) Sort Employees using Stream API

-> Common real-time/interview coding scenario - given a List of Employee objects, sort them based on DIFFERENT criteria

Ex (Setup - Employee class)::

	class Employee {
		String name;
		double salary;
		int age;

		//constructor, getters
	}

	List<Employee> employees = Arrays.asList(
			new Employee("John", 50000, 28),
			new Employee("Mike", 70000, 35),
			new Employee("Sara", 60000, 25)
	);

1) Sort by Salary (Ascending - default natural order for numbers)::

	List<Employee> sortedBySalary = employees.stream()
			.sorted(Comparator.comparingDouble(Employee::getSalary))
			.collect(Collectors.toList());

2) Sort by Salary (DESCENDING order)::

	List<Employee> sortedBySalaryDesc = employees.stream()
			.sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
			.collect(Collectors.toList());

3) Sort by Name (Alphabetically)::

	List<Employee> sortedByName = employees.stream()
			.sorted(Comparator.comparing(Employee::getName))
			.collect(Collectors.toList());

4) Sort by MULTIPLE Fields (Ex: First by Age, THEN by Salary if ages are equal)::

	List<Employee> sortedByAgeAndSalary = employees.stream()
			.sorted(Comparator.comparingInt(Employee::getAge)
					.thenComparing(Employee::getSalary))
			.collect(Collectors.toList());

5) Get TOP 3 highest paid Employees::

	List<Employee> top3 = employees.stream()
			.sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
			.limit(3)
			.collect(Collectors.toList());

Interview Answer (Short):
"To sort Employees using Stream API, we use the sorted() intermediate operation combined with a Comparator - Comparator.comparing() or comparingDouble()/comparingInt() for a specific field, .reversed() to flip the order to descending, and .thenComparing() to add a secondary sort criteria when primary values are equal. Combined with limit(n), this also lets us easily extract things like the top N highest paid employees in one clean pipeline."
