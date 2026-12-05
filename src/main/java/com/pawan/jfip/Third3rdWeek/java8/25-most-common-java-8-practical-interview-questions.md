# 25) Most Common Java 8 Practical Interview Questions

-> This question covers the MOST FREQUENTLY asked coding problems that test practical Java 8 knowledge in interviews

1) Sum of all numbers in a list

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
		int sum = numbers.stream().mapToInt(Integer::intValue).sum();

2) Find the longest string in a list

		List<String> words = Arrays.asList("Java", "Python", "JavaScript", "Go");
		String longest = words.stream()
				.max(Comparator.comparingInt(String::length))
				.orElse("");

3) Count occurrences of each character in a string

		String text = "hello world";
		Map<Character, Long> charCount = text.chars()
				.mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(c -> c, Collectors.counting()));

4) Remove duplicates from a list while preserving order

		List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 1, 5);
		List<Integer> unique = numbers.stream()
				.distinct()
				.collect(Collectors.toList());

5) Join strings with a delimiter

		List<String> words = Arrays.asList("Java", "is", "awesome");
		String sentence = words.stream().collect(Collectors.joining(" "));

6) Find the average of numbers

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
		double average = numbers.stream().mapToInt(Integer::intValue).average().orElse(0);

7) Partition list into even and odd numbers

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
		Map<Boolean, List<Integer>> partitioned = numbers.stream()
				.collect(Collectors.partitioningBy(n -> n % 2 == 0));

8) Convert string list to uppercase list

		List<String> words = Arrays.asList("java", "python", "javascript");
		List<String> upperCase = words.stream()
				.map(String::toUpperCase)
				.collect(Collectors.toList());

9) Find first element matching a condition

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
		Optional<Integer> firstEven = numbers.stream()
				.filter(n -> n % 2 == 0)
				.findFirst();

10) Check if all elements satisfy a condition

		List<String> words = Arrays.asList("Java", "Python", "JavaScript");
		boolean allLong = words.stream().allMatch(s -> s.length() > 2);

11) Create a stream from array and process it

		String[] array = {"a", "b", "c"};
		List<String> result = Arrays.stream(array)
				.map(String::toUpperCase)
				.collect(Collectors.toList());

12) Limit and skip operations

		List<Integer> numbers = IntStream.range(1, 11).boxed().collect(Collectors.toList());
		List<Integer> middle = numbers.stream()
				.skip(3)      //skip first 3
				.limit(4)     //take next 4
				.collect(Collectors.toList());  //4,5,6,7

13) Stream cannot be reused (common mistake)

		Stream<String> stream = list.stream();
		stream.forEach(System.out::println);  //OK
		//stream.count();  //ERROR: IllegalStateException - stream already consumed

14) Convert map to list of values

		Map<String, Integer> map = Map.of("a", 1, "b", 2);
		List<Integer> values = map.values().stream().collect(Collectors.toList());

15) Find maximum and minimum in a list

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
		int max = numbers.stream().max(Integer::compareTo).orElse(0);
		int min = numbers.stream().min(Integer::compareTo).orElse(0);

Interview Answer (Short):
"The most common Java 8 practical interview questions include using Stream API for data processing - like summing numbers with mapToInt().sum(), finding the longest string with max() and Comparator.comparingInt(), counting characters with groupingBy(), removing duplicates with distinct(), joining strings with Collectors.joining(), calculating averages, partitioning lists with partitioningBy(), converting to uppercase with map(), finding elements with findFirst(), checking conditions with allMatch/anyMatch, and using limit/skip operations. The key patterns are understanding intermediate vs terminal operations, using appropriate collectors, and remembering that streams can only be consumed once."
