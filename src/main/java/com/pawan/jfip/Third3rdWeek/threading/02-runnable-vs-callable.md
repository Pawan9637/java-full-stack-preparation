# 02) Runnable Vs Callable

Runnable (java.lang.Runnable)

	-> Functional Interface, AVAILABLE SINCE Java 1.0
	-> Single Abstract Method: void run()
	-> Does NOT RETURN any RESULT (return type is "void")
	-> CANNOT THROW a CHECKED exception (the run() method's SIGNATURE doesn't ALLOW it - we can ONLY throw UNCHECKED/RuntimeExceptions FROM INSIDE run())
	-> Used WHEN we just need to EXECUTE a TASK WITHOUT needing a RESULT BACK

	Ex::
		Runnable task = () -> {
			System.out.println("Task running");
		};

		Thread thread = new Thread(task);
		thread.start();

Callable<V> (java.util.concurrent.Callable)

	-> Functional Interface, INTRODUCED in Java 5 (java.util.concurrent package), as PART of the CONCURRENCY UTILITIES
	-> Single Abstract Method: V call() throws Exception
	-> RETURNS a RESULT of TYPE V (GENERIC type, can be ANY type WE specify)
	-> CAN THROW CHECKED exceptions (the SIGNATURE explicitly DECLARES "throws Exception")
	-> Used WHEN we NEED a RESULT BACK from the ASYNCHRONOUS task, OR NEED to HANDLE checked EXCEPTIONS
	-> Used WITH ExecutorService (CANNOT be DIRECTLY passed to a PLAIN Thread CONSTRUCTOR, UNLIKE Runnable)

	Ex::
		Callable<Integer> task = () -> {
			return 10 + 20;  //RETURNS a result
		};

		ExecutorService executor = Executors.newSingleThreadExecutor();
		Future<Integer> future = executor.submit(task);  //submit() RETURNS a Future, REPRESENTING the PENDING result

		Integer result = future.get();  //BLOCKS until RESULT is READY, then RETURNS it
		System.out.println(result);      //30

		executor.shutdown();

Quick Comparison Summary:

		-> Runnable: run() -> void, NO checked exceptions, USED with PLAIN Thread OR ExecutorService
		-> Callable: call() -> RETURNS V, CAN throw checked exceptions, USED ONLY with ExecutorService (RETURNS a Future)

Interview Answer (Short):
"Runnable, available since Java 1.0, has a run() method that returns void and cannot throw checked exceptions - it's used for tasks that don't need to return a result. 
Callable, introduced in Java 5 as part of the concurrency utilities, has a call() method that returns a generic result type V and can throw checked exceptions - it's used with ExecutorService when we need to get a result back from an asynchronous task, typically via a Future object returned from executor.submit()."
