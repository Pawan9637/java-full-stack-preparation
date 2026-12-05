# 01) What are the Features introduced in Java 8 ?

-> Java 8 (released in 2014) is considered one of the MOST IMPORTANT releases in Java's history, because it introduced FUNCTIONAL PROGRAMMING concepts into Java (which was traditionally a PURELY Object Oriented language)

-> Major Features introduced in Java 8:

1) Lambda Expressions

		-> Allows writing ANONYMOUS FUNCTIONS in a CONCISE way, enables functional style programming

2) Functional Interfaces

		-> Interfaces with EXACTLY ONE abstract method, used as the TARGET TYPE for Lambda Expressions

3) Stream API

		-> Used to process COLLECTIONS of data in a FUNCTIONAL, DECLARATIVE style (filter, map, reduce, collect etc)

4) Default and Static Methods in Interfaces

		-> Interfaces can now have METHOD IMPLEMENTATIONS (not just abstract methods), using "default" and "static" keywords

5) Method References

		-> A SHORTHAND notation for Lambda Expressions that just CALL an EXISTING method (Ex: ClassName::methodName)

6) Optional Class

		-> A container class used to represent a value that MAY OR MAY NOT be present, helps avoid NullPointerException

7) New Date and Time API (java.time package)

		-> Replaced the OLD, problematic java.util.Date and java.util.Calendar classes with a MODERN, IMMUTABLE, thread-safe Date/Time API

8) Nashorn JavaScript Engine

		-> A NEW JavaScript engine to execute JavaScript code from within Java applications (deprecated in later versions)

9) CompletableFuture (java.util.concurrent)

		-> Enhanced support for ASYNCHRONOUS programming, allowing us to write NON-BLOCKING code with callback support

10) Collectors Class

		-> Utility class providing READY-MADE collector implementations for Stream API (Ex: toList(), groupingBy(), joining())

11) Parallel Streams

		-> Allows Stream operations to be EXECUTED IN PARALLEL across multiple CPU cores, for better performance on large datasets

Interview Answer (Short):
"Java 8 was a major release that introduced functional programming into Java - the key features include Lambda Expressions 
for writing concise anonymous functions, Functional Interfaces, the Stream API for processing,
default and static methods in interfaces, Method References, the Optional class to avoid NullPointerException, a completely new Date and Time API, 
and CompletableFuture for improved asynchronous programming."
