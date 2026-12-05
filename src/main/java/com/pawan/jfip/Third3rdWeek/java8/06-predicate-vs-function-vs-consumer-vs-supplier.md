# 06) Predicate Vs Function Vs Consumer Vs Supplier

Predicate<T>
	-> Input: ONE (type T)
	-> Output: boolean
	-> Method: test(T t)
	-> Purpose: CONDITION CHECKING / FILTERING
	-> Real-time use: filter() operation in Stream API

	Ex::
		Predicate<String> isEmpty = str -> str.isEmpty();
		list.stream().filter(isEmpty.negate()).collect(Collectors.toList()); //filter NON-empty strings

Function<T, R>
	-> Input: ONE (type T)
	-> Output: R (DIFFERENT type possible)
	-> Method: apply(T t)
	-> Purpose: TRANSFORMATION / MAPPING data from one type to another
	-> Real-time use: map() operation in Stream API

	Ex::
		Function<Employee, String> getEmployeeName = emp -> emp.getName();
		List<String> names = employeeList.stream().map(getEmployeeName).collect(Collectors.toList());

Consumer<T>
	-> Input: ONE (type T)
	-> Output: NOTHING (void)
	-> Method: accept(T t)
	-> Purpose: PERFORMING AN ACTION (side effect) on the input, WITHOUT returning anything
	-> Real-time use: forEach() operation in Stream API/Collections

	Ex::
		Consumer<Employee> printEmployee = emp -> System.out.println(emp.getName());
		employeeList.forEach(printEmployee);

Supplier<T>
	-> Input: NOTHING
	-> Output: T (a VALUE)
	-> Method: get()
	-> Purpose: SUPPLYING/GENERATING/PRODUCING a value (often used for LAZY initialization, or generating DEFAULT values)
	-> Real-time use: Optional.orElseGet(), generating values on-demand

	Ex::
		Supplier<List<String>> listSupplier = () -> new ArrayList<>();
		List<String> newList = listSupplier.get();

Quick Memory Trick (Real-time framing):

		-> Predicate -> "Should I keep this?" (returns yes/no -> boolean)
		-> Function  -> "Convert this into something else" (Input -> Output, possibly different types)
		-> Consumer  -> "Do something with this, don't give me anything back" (Input -> void)
		-> Supplier  -> "Give me something, I'm not giving you anything" (nothing -> Output)

Interview Answer (Short):
"Predicate takes an input and returns a boolean, used for filtering/condition checks. Function takes an input and transforms it into a possibly different type output, used for mapping/transformation. Consumer takes an input and performs an action without returning anything, used for side-effects like printing. Supplier takes no input and produces/generates a value, often used for lazy or on-demand value creation. These map naturally to Stream API operations: Predicate to filter(), Function to map(), Consumer to forEach(), and Supplier to things like Optional.orElseGet()."
