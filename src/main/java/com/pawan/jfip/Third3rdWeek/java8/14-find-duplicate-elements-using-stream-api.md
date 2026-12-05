# 14) Find Duplicate Elements using Stream API

-> Common real-time/interview coding scenario - given a List, find elements that appear MORE THAN ONCE

Approach: Use a HashSet to track "seen" elements, and filter() for elements that FAIL to be added (meaning they were ALREADY present)

Ex::

	List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6);

	Set<Integer> seen = new HashSet<>();

	List<Integer> duplicates = numbers.stream()
			.filter(num -> !seen.add(num))  //add() returns FALSE if element ALREADY exists -> filter KEEPS those
			.collect(Collectors.toList());

	System.out.println(duplicates);  //[2, 1]  (elements that appeared more than once)

Alternative Approach: Using Collectors.groupingBy() + Collectors.counting() (finds elements with COUNT > 1)

Ex::

	List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6);

	List<Integer> duplicates = numbers.stream()
			.collect(Collectors.groupingBy(num -> num, Collectors.counting()))  //groups by value, counts occurrences
			.entrySet()
			.stream()
			.filter(entry -> entry.getValue() > 1)  //keep ONLY entries with count > 1
			.map(Map.Entry::getKey)                  //extract just the KEY (the duplicate value)
			.collect(Collectors.toList());

	System.out.println(duplicates);  //[1, 2]

Note: First approach (HashSet + filter) is MORE CONCISE and generally PREFERRED for THIS specific scenario; the SECOND approach (groupingBy + counting) is MORE FLEXIBLE if you ALSO need to know HOW MANY TIMES each element repeated (not just WHETHER it's a duplicate)

Interview Answer (Short):
"To find duplicate elements using Stream API, the most concise approach is to use a HashSet alongside filter() - since HashSet's add() method returns false if an element is already present, we filter the stream to keep only elements where add() returns false, meaning they've already been seen before. An alternative, more flexible approach uses Collectors.groupingBy() combined with Collectors.counting() to group elements and count their occurrences, then filter for those with a count greater than one - this approach is preferred if we also need to know the exact occurrence count of each duplicate."
