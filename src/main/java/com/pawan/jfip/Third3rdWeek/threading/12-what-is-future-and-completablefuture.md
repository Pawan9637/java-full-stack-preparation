# 12) What is Future and CompletableFuture ?

(Note: We covered CompletableFuture EXTENSIVELY in OUR PREVIOUS Java 8 notes - here's the COMPARISON FOCUSED specifically on the MULTITHREADING ANGLE, ALONGSIDE Future)

Future<V> (java.util.concurrent.Future) - AVAILABLE SINCE Java 5

	-> REPRESENTS the RESULT of an ASYNCHRONOUS COMPUTATION that MAY NOT have COMPLETED YET
	-> RETURNED by ExecutorService.submit(Callable<V> task)

	Key Methods:

			get()              -> RETRIEVES the RESULT, BLOCKING the CALLING Thread UNTIL the RESULT is READY (OR THROWS an EXCEPTION IF the TASK FAILED)
			get(timeout, unit) -> RETRIEVES the RESULT, BUT ONLY WAITS UP TO the SPECIFIED TIMEOUT (THROWS TimeoutException IF NOT READY in TIME)
			isDone()           -> CHECKS IF the TASK has COMPLETED (WITHOUT BLOCKING)
			cancel(boolean)    -> ATTEMPTS to CANCEL the TASK's EXECUTION
			isCancelled()      -> CHECKS IF the TASK was CANCELLED

	LIMITATIONS of Future (WHY CompletableFuture was NEEDED):

			1) get() is BLOCKING -> NO TRUE "NON-BLOCKING" WAY to be NOTIFIED WHEN the RESULT is READY (we MUST CALL get() and WAIT, OR REPEATEDLY POLL isDone())
			2) NO WAY to CHAIN/COMBINE MULTIPLE ASYNC TASKS TOGETHER (Ex: "WHEN TASK A FINISHES, AUTOMATICALLY START TASK B USING A's RESULT")
			3) NO WAY to MANUALLY COMPLETE a Future, OR ATTACH a CALLBACK
			4) LIMITED EXCEPTION HANDLING SUPPORT

	Ex::
		ExecutorService executor = Executors.newSingleThreadExecutor();

		Future<Integer> future = executor.submit(() -> {
			Thread.sleep(2000);  //SIMULATING a LONG-RUNNING TASK
			return 42;
		});

		System.out.println("Doing OTHER work WHILE task RUNS...");

		Integer result = future.get();  //BLOCKS HERE UNTIL the RESULT is READY (AFTER 2 seconds)
		System.out.println("Result: " + result);

		executor.shutdown();

CompletableFuture<T> (java.util.concurrent.CompletableFuture) - INTRODUCED in Java 8

	-> an ENHANCEMENT/EVOLUTION of Future, SOLVING ALL its LIMITATIONS
	-> SUPPORTS TRUE NON-BLOCKING, CALLBACK-BASED ASYNCHRONOUS PROGRAMMING
	-> ALLOWS CHAINING and COMBINING MULTIPLE ASYNC OPERATIONS (thenApply, thenCombine, thenCompose ETC)
	-> SUPPORTS MANUAL COMPLETION (complete() METHOD) and PROPER EXCEPTION HANDLING (exceptionally(), handle())

	Ex (NON-BLOCKING CALLBACK, INSTEAD of BLOCKING get())::

		CompletableFuture.supplyAsync(() -> {
			//LONG-RUNNING TASK
			return 42;
		}).thenAccept(result -> {
			System.out.println("Result RECEIVED: " + result);  //CALLBACK - EXECUTES AUTOMATICALLY WHEN RESULT is READY, NO BLOCKING NEEDED
		});

		System.out.println("MAIN Thread CONTINUES IMMEDIATELY, WITHOUT WAITING");

Quick Comparison Summary:

		-> Future: BASIC, BLOCKING get(), NO CHAINING/COMBINING CAPABILITY, AVAILABLE SINCE Java 5
		-> CompletableFuture: ADVANCED, SUPPORTS NON-BLOCKING CALLBACKS, CHAINING (thenApply/thenAccept), COMBINING MULTIPLE Futures (thenCombine), MANUAL COMPLETION, BETTER EXCEPTION HANDLING - INTRODUCED in Java 8

Interview Answer (Short):
"Future, available since Java 5, represents the result of an asynchronous computation, but its get() method blocks the calling thread until the result is ready, and it provides no way to chain or combine multiple asynchronous tasks together. CompletableFuture, introduced in Java 8, solves these limitations by supporting true non-blocking, callback-based programming through methods like thenApply() and thenAccept(), allowing us to chain transformations and combine multiple independent async tasks using thenCombine(), along with proper exception handling via exceptionally() - making it the preferred choice for modern asynchronous programming in Java."
