# 18) Find Second Highest Salary using Stream API

-> Common real-time/interview coding scenario - a CLASSIC question, frequently asked to test Stream API + sorting/distinct knowledge

Ex (Setup)::

	class Employee {
		String name;
		double salary;
	}

	List<Employee> employees = Arrays.asList(
			new Employee("John", 50000),
			new Employee("Mike", 70000),
			new Employee("Sara", 70000),  //NOTE: duplicate salary value with Mike
			new Employee("Raj", 60000)
	);

Approach 1: Using sorted() + distinct() + skip() + findFirst()

	Optional<Double> secondHighestSalary = employees.stream()
			.map(Employee::getSalary)                          //extract just salaries
			.distinct()                                          //REMOVE duplicate salary VALUES (IMPORTANT - otherwise Mike & Sara's same 70000 would count as TWO separate "highest" values)
			.sorted(Comparator.reverseOrder())                  //sort DESCENDING (highest first)
			.skip(1)                                              //SKIP the highest (1st) value
			.findFirst();                                         //the NEXT one is the SECOND highest

	secondHighestSalary.ifPresent(System.out::println);  //60000.0

Approach 2: Using sorted() + distinct() + collect to List + get(index)

	List<Double> distinctSortedSalaries = employees.stream()
			.map(Employee::getSalary)
			.distinct()
			.sorted(Comparator.reverseOrder())
			.collect(Collectors.toList());

	if (distinctSortedSalaries.size() >= 2) {
		System.out.println(distinctSortedSalaries.get(1));  //index 1 = SECOND highest
	}

IMPORTANT Note about WHY "distinct()" matters here:

		-> WITHOUT distinct(): if we have salaries [70000, 70000, 60000, 50000] (Mike AND Sara both earn 70000)
		-> SORTED descending: [70000, 70000, 60000, 50000]
		-> skip(1) -> SKIPS only ONE 70000, the NEXT element is STILL 70000 (Sara's), NOT 60000
		-> This gives an INCORRECT result if the QUESTION means "find the second DISTINCT/UNIQUE highest salary VALUE" (which is the TYPICAL intended meaning in interviews)
		-> So we MUST apply distinct() BEFORE sorted()+skip() to get the CORRECT "second highest UNIQUE value"

Generalizing to "Nth Highest Salary" (using SAME pattern, just change skip value)::

	long n = 3; //find 3rd highest

	Optional<Double> nthHighest = employees.stream()
			.map(Employee::getSalary)
			.distinct()
			.sorted(Comparator.reverseOrder())
			.skip(n - 1)         //skip(N-1) to land on the Nth highest
			.findFirst();

Interview Answer (Short):
"To find the second highest salary using Stream API, we map employees to their salaries, apply distinct() to remove duplicate salary values (which is critical, otherwise two employees with the same highest salary would incorrectly cause skip(1) to still land on the same value), sort in descending order, skip the first element, and use findFirst() to get the next one. This same pattern generalizes easily to find the Nth highest value by using skip(N-1) instead of skip(1)."
