# 22) Parallel Stream Vs Stream

Sequential Stream (default)
	-> Processes elements ONE by ONE, in a SINGLE thread
	-> Uses the SAME thread that called the stream operation
	-> PREDICTABLE order of execution (maintains encounter order)
	-> GOOD for:
			- SMALL collections
			- Operations that are NOT CPU-intensive
			- When ORDER matters and needs to be preserved
			- When SHARED resources are being accessed (avoids synchronization issues)

Parallel Stream
	-> Processes elements ACROSS MULTIPLE threads (using the common ForkJoinPool)
	-> Automatically splits the work into chunks and processes them in parallel
	-> POTENTIALLY FASTER for LARGE datasets and CPU-intensive operations
	-> BAD for:
			- SMALL collections (overhead of parallelization outweighs benefits)
			- I/O-bound operations (Ex: database calls, network requests)
			- When ORDER matters (parallel processing may change encounter order)
			- When SHARED mutable state is involved (can cause race conditions)

How to create a Parallel Stream:

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

		//Sequential (default):
		numbers.stream().forEach(System.out::println);

		//Parallel:
		numbers.parallelStream().forEach(System.out::println);

		//OR convert sequential to parallel:
		numbers.stream().parallel().forEach(System.out::println);

Performance Considerations:

	1) SIZE matters - Parallel streams are ONLY beneficial for LARGE collections (typically thousands+ elements)

	2) CPU-intensive tasks benefit MOST - Ex: complex calculations, transformations
		I/O-bound tasks DON'T benefit - Ex: database calls, network requests (bottleneck is I/O, not CPU)

	3) Thread Safety is CRITICAL - Avoid shared mutable state in parallel operations

	4) ORDER may not be preserved - Use forEachOrdered() if order matters in parallel streams

Ex (Parallel Stream for CPU-intensive task)::

		List<Integer> numbers = IntStream.range(1, 1_000_000).boxed().collect(Collectors.toList());

		//Sequential:
		long start = System.currentTimeMillis();
		long sumSeq = numbers.stream().mapToLong(n -> n * n).sum();
		long seqTime = System.currentTimeMillis() - start;

		//Parallel:
		start = System.currentTimeMillis();
		long sumParallel = numbers.parallelStream().mapToLong(n -> n * n).sum();
		long parallelTime = System.currentTimeMillis() - start;

Common Pitfalls:

		- Using parallel streams for SMALL datasets (slower due to overhead)
		- Using parallel streams for I/O operations (no benefit, can cause thread pool exhaustion)
		- Modifying shared state in parallel operations (race conditions, incorrect results)

Interview Answer (Short):
"Sequential Stream processes elements one by one in a single thread, maintaining order and being predictable, while Parallel Stream splits work across multiple threads using the common ForkJoinPool for potentially faster processing of large, CPU-intensive datasets. Parallel streams are beneficial for large collections with CPU-bound operations, but they have overhead that makes them slower for small datasets, and they can cause issues with shared mutable state or when order matters. The key is to use parallel streams only when the benefits outweigh the costs - typically for large, computational tasks rather than I/O-bound operations or small datasets."
