# 13) Intermediate Vs Terminal Operations

Intermediate Operations
	-> Operations that RETURN a NEW Stream (allowing FURTHER CHAINING of MORE operations)
	-> They are LAZY -> they DON'T execute IMMEDIATELY, they just BUILD UP the "processing plan" (recipe), WAITING for a Terminal Operation to actually TRIGGER execution
	-> A Stream Pipeline CAN have ZERO, ONE, or MULTIPLE Intermediate Operations chained together

	Common Intermediate Operations:

			filter()    -> selects elements based on condition
			map()       -> transforms each element
			flatMap()   -> transforms AND flattens nested structures
			sorted()    -> sorts elements
			distinct()  -> removes duplicates
			limit(n)    -> restricts Stream to FIRST n elements
			skip(n)     -> SKIPS the first n elements
			peek()      -> performs an action on EACH element WITHOUT consuming the Stream (mainly used for DEBUGGING)

Terminal Operations
	-> Operations that TRIGGER the ACTUAL EXECUTION of the ENTIRE Stream pipeline, and produce a NON-STREAM result (or a side effect)
	-> A Stream Pipeline MUST have EXACTLY ONE Terminal Operation (it's the operation that ACTUALLY "runs" everything)
	-> Once a Terminal Operation is called, the Stream is CONSUMED and CANNOT be reused again

	Common Terminal Operations:

			collect()       -> gathers elements into a Collection (List, Set, Map etc)
			forEach()       -> performs an action on EACH element (no return value)
			count()         -> returns the COUNT of elements
			reduce()        -> combines all elements into a SINGLE result (Ex: sum, product)
			anyMatch()      -> returns boolean -> TRUE if ANY element matches a condition
			allMatch()      -> returns boolean -> TRUE if ALL elements match a condition
			noneMatch()     -> returns boolean -> TRUE if NO elements match a condition
			findFirst()     -> returns the FIRST element (wrapped in Optional)
			findAny()       -> returns ANY element (wrapped in Optional, useful in PARALLEL streams)
			min() / max()   -> returns the MINIMUM/MAXIMUM element (based on a Comparator)
			toArray()       -> converts Stream into an Array

Ex (Full Pipeline showing BOTH types together)::

	List<String> result = names.stream()      //SOURCE
			.filter(name -> name.length() > 3)  //INTERMEDIATE
			.map(String::toUpperCase)            //INTERMEDIATE
			.sorted()                             //INTERMEDIATE
			.collect(Collectors.toList());        //TERMINAL (triggers EVERYTHING above)

Important Note: WITHOUT a Terminal Operation, NOTHING happens - the Intermediate Operations are JUST "QUEUED UP" but NEVER actually executed. This is a COMMON BEGINNER MISTAKE - writing filter()/map() and EXPECTING them to execute immediately, but FORGETTING to add a Terminal Operation at the end

Interview Answer (Short):
"Intermediate Operations like filter(), map(), and sorted() return a new Stream, allowing further chaining, and they are lazy - they don't execute until a Terminal Operation is invoked. Terminal Operations like collect(), forEach(), and reduce() actually trigger the execution of the entire pipeline and produce a non-Stream result, after which the Stream is consumed and cannot be reused. A common beginner mistake is writing only intermediate operations and forgetting the terminal operation, which means nothing actually executes."
