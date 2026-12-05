# 10) How Stream API works internally ?

-> Stream API works based on the concept of a "Stream Pipeline", which consists of THREE parts:

1) Source

		-> WHERE the data comes from (Collection, Array, I/O channel, Stream.of() etc)

2) Intermediate Operations (ZERO or MORE)

		-> Operations like filter(), map(), sorted(), distinct() etc
		-> These RETURN a NEW Stream (allowing CHAINING of multiple operations)
		-> They are LAZY -> they DON'T execute IMMEDIATELY when called, they just BUILD UP a "recipe"/plan of what needs to be done

3) Terminal Operation (EXACTLY ONE, MANDATORY to actually trigger processing)

		-> Operations like collect(), forEach(), count(), reduce(), sum() etc
		-> These TRIGGER the ACTUAL EXECUTION of the ENTIRE pipeline (all the intermediate operations get EXECUTED only NOW)
		-> Returns a NON-STREAM result (Ex: a List, a single value, void)

How LAZY EVALUATION works internally (Step-by-step):

Ex::

	List<String> result = names.stream()
			.filter(name -> {
				System.out.println("Filtering: " + name);
				return name.length() > 3;
			})
			.map(name -> {
				System.out.println("Mapping: " + name);
				return name.toUpperCase();
			})
			.collect(Collectors.toList());  //TERMINAL operation - triggers everything

-> WITHOUT lazy evaluation, you might EXPECT: ALL filter() calls happen first for ALL elements, THEN ALL map() calls happen for ALL elements (Two SEPARATE PASSES)

-> But Stream API ACTUALLY processes ELEMENT BY ELEMENT, applying ALL pipeline stages to ONE element BEFORE moving to the NEXT element (called "Single-Pass Processing" or "Vertical Processing", as opposed to "Horizontal Processing")

		-> For "John" -> filter("John") -> PASSES -> map("John") -> "JOHN" -> added to result
		-> For "Al"   -> filter("Al")   -> FAILS  -> SKIPPED entirely (map() is NEVER even called for "Al" !)
		-> For "Mike" -> filter("Mike") -> PASSES -> map("Mike") -> "MIKE" -> added to result

-> This is MUCH MORE EFFICIENT than processing ALL elements through filter() FIRST (creating an intermediate list), and THEN processing ALL through map() (creating ANOTHER intermediate list) - Stream API AVOIDS creating these UNNECESSARY intermediate collections altogether

Why does this LAZY, SINGLE-PASS design MATTER (Performance benefit) ?

		1) AVOIDS unnecessary processing -> if an element FAILS the filter() check, it's NEVER even passed to subsequent operations (map, etc) - SAVES processing time
		2) AVOIDS creating MULTIPLE intermediate Collections in memory (which traditional loop-based, step-by-step approaches WOULD create)
		3) Allows SHORT-CIRCUITING operations (Ex: findFirst(), anyMatch(), limit()) to STOP processing EARLY, as soon as the result is DETERMINED, WITHOUT processing the REMAINING elements

Interview Answer (Short):
"Stream API works through a pipeline consisting of a Source, zero or more lazy Intermediate Operations (like filter, map) that just build up a processing plan without executing immediately, and exactly one Terminal Operation (like collect, forEach) which actually triggers execution of the entire pipeline. Internally, Stream API processes data element-by-element through the entire pipeline (rather than doing one operation for all elements, then the next operation for all elements), which avoids creating unnecessary intermediate collections and allows short-circuiting operations like findFirst() or anyMatch() to stop processing as soon as the result is determined."
