# 21) What is CompletableFuture ?

-> CompletableFuture<T> is a class introduced in Java 8 (java.util.concurrent) that represents a FUTURE result of an ASYNCHRONOUS computation, with the ability to COMPLETE it EXPLICITLY and CHAIN multiple asynchronous operations together

-> It's an ENHANCED version of the older Future<T> interface, providing MUCH MORE POWERFUL capabilities for NON-BLOCKING asynchronous programming

Problems with the OLD Future<T>:

		1) Could NOT be completed MANUALLY (only by the async task itself)
		2) Could NOT attach CALLBACKS to run when the result is ready (had to BLOCK with get() or poll with isDone())
		3) Could NOT CHAIN multiple async operations together easily
		4) Could NOT handle EXCEPTIONS gracefully within the async pipeline

How CompletableFuture SOLVES these problems:

1) Can be COMPLETED Explicitly

		CompletableFuture<String> future = new CompletableFuture<>();

		//Later, when result is ready:
		future.complete("Result is ready!");

2) Supports NON-BLOCKING Callbacks

		CompletableFuture.supplyAsync(() -> "Hello")
				.thenAccept(result -> System.out.println("Got: " + result));  //runs when ready, NO blocking

3) CHAINING Operations (thenApply, thenCompose, thenAccept)

		CompletableFuture.supplyAsync(() -> "Hello")
				.thenApply(s -> s + " World")
				.thenApply(String::toUpperCase)
				.thenAccept(System.out::println);  //prints "HELLO WORLD"

4) EXCEPTION Handling (exceptionally, handle)

		CompletableFuture.supplyAsync(() -> {
			if (true) throw new RuntimeException("Something went wrong");
			return "Success";
		})
		.exceptionally(ex -> {
			System.out.println("Error: " + ex.getMessage());
			return "Default Value";  //fallback value when exception occurs
		})
		.thenAccept(System.out::println);

5) COMBINING Multiple Futures (thenCombine, allOf, anyOf)

		CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> "Hello");
		CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> "World");

		CompletableFuture<String> combined = future1.thenCombine(future2, (s1, s2) -> s1 + " " + s2);

Common Use Cases:

		- Making MULTIPLE API calls in PARALLEL and combining results
		- Building NON-BLOCKING, responsive UI applications
		- Implementing MICROSERVICE communication patterns
		- Creating PIPELINES of asynchronous operations with proper error handling

Interview Answer (Short):
"CompletableFuture is Java 8's enhanced version of Future that enables powerful non-blocking asynchronous programming - unlike the old Future which required blocking with get(), CompletableFuture supports explicit completion, non-blocking callbacks with thenAccept(), chaining operations with thenApply(), and proper exception handling with exceptionally(). It allows building pipelines of async operations that can be combined using thenCombine(), allOf(), or anyOf(), making it ideal for parallel API calls, responsive applications, and microservice communication patterns."
