# 17) Comparable Vs Comparator

## Comparable

	-> Interface in java.lang package
	-> Used for NATURAL ordering of objects
	-> Class implements Comparable interface to define its own natural sorting order
	-> Only ONE sorting order can be defined per class
	-> Method: compareTo(T obj) -> returns negative, zero, or positive integer

## Comparator

	-> Interface in java.util package
	-> Used for CUSTOM ordering of objects
	-> Separate class implements Comparator interface to define sorting logic
	-> MULTIPLE sorting orders can be defined (by creating multiple Comparator implementations)
	-> Method: compare(T obj1, T obj2) -> returns negative, zero, or positive integer

## When to use which:

		-> Use Comparable when: There's a NATURAL/DEFAULT ordering for the class (Ex: Employee by ID, Student by Roll Number)
		-> Use Comparator when: Need MULTIPLE sorting strategies or sorting by different criteria (Ex: Employee by salary, by name, by department)

## Example: Comparable

```java
class Employee implements Comparable<Employee> {
    private int id;
    private String name;
    
    @Override
    public int compareTo(Employee other) {
        return this.id - other.id; //natural ordering by ID
    }
}

List<Employee> employees = Arrays.asList(new Employee(2, "John"), new Employee(1, "Mike"));
Collections.sort(employees); //uses natural ordering (by ID)
```

## Example: Comparator

```java
class Employee {
    private int id;
    private String name;
    private double salary;
}

//Sort by name
Comparator<Employee> byName = (e1, e2) -> e1.getName().compareTo(e2.getName());

//Sort by salary
Comparator<Employee> bySalary = (e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary());

List<Employee> employees = ...;
Collections.sort(employees, byName);    //custom sorting by name
Collections.sort(employees, bySalary); //custom sorting by salary
```

## Key Differences:

		1) Package: Comparable (java.lang) vs Comparator (java.util)
		2) Method signature: compareTo(T) vs compare(T, T)
		3) Location: Implemented in the class itself vs separate class
		4) Number of orderings: One natural order vs multiple custom orders
		5) Modification: Requires modifying the class vs no modification needed

## Real-time usage:

		-> Comparable: Used when the class has a clear natural ordering (Ex: String, Integer, Date all implement Comparable)
		-> Comparator: Used when you need to sort by different criteria or can't modify the class (Ex: sorting third-party classes)

## Interview Answer (Short):

"Comparable is used for natural ordering and is implemented within the class itself using the compareTo() method, allowing only one sorting order. Comparator is used for custom ordering and is implemented as a separate class using the compare() method, enabling multiple sorting strategies. Use Comparable when there's a clear default order (like sorting Employees by ID), and use Comparator when you need multiple sorting options or can't modify the original class (like sorting by name, salary, or department)."
