# 10) What is ExecutorService ?

-> ExecutorService (java.util.concurrent.ExecutorService) is an INTERFACE that PROVIDES a HIGHER-LEVEL, MORE CONVENIENT way to MANAGE and EXECUTE THREADS, COMPARED to MANUALLY CREATING and MANAGING "new Thread()" OBJECTS DIRECTLY

-> PROBLEMS with MANUALLY CREATING Threads (WHY ExecutorService is NEEDED):

		1) CREATING a NEW Thread for EVERY Task is EXPENSIVE (THREAD CREATION/DESTRUCTION has SIGNIFICANT OVERHEAD)
		2) NO BUILT-IN WAY to LIMIT the NUMBER of CONCURRENTLY RUNNING Threads (CAN lead to RESOURCE EXHAUSTION IF TOO MANY Threads are CREATED UNCONTROLLED)
		3) NO EASY WAY to GET a RESULT BACK from a Thread (PLAIN Thread CLASS DOESN'T SUPPORT RETURNING VALUES)
		4) NO BUILT-IN WAY to MANAGE/TRACK the LIFECYCLE of MULTIPLE Threads (Ex: WAITING for ALL to COMPLETE, CANCELING them, ETC)

-> ExecutorService SOLVES these PROBLEMS by PROVIDING:

		1) THREAD POOLING -> REUSES a FIXED/MANAGED SET of Threads, INSTEAD of CREATING a NEW Thread for EVERY TASK (MUCH MORE EFFICIENT)
		2) TASK SUBMISSION METHODS -> submit(), execute(), invokeAll(), invokeAny()
		3) RESULT HANDLING via Future -> submit(Callable) RETURNS a Future, WHICH can be USED to RETRIEVE the RESULT LATER
		4) LIFECYCLE MANAGEMENT -> shutdown(), shutdownNow(), awaitTermination()

Creating an ExecutorService (Using the "Executors" FACTORY Class):

	ExecutorService executor = Executors.newFixedThreadPool(5);   //POOL of 5 Threads

	//OR OTHER COMMON TYPES:
	ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor();   //ONLY 1 Thread, PROCESSES TASKS SEQUENTIALLY
	ExecutorService cachedThreadPool = Executors.newCachedThreadPool();            //CREATES NEW Threads AS NEEDED, REUSES IDLE ONES (UNBOUNDED, USE WITH CAUTION)
	ExecutorService scheduledExecutor = Executors.newScheduledThreadPool(2);       //FOR SCHEDULING TASKS to RUN PERIODICALLY/AFTER a DELAY

Submitting Tasks::

	//USING execute() - for Runnable, NO RESULT EXPECTED:
	executor.execute(() -> System.out.println("Task running"));

	//USING submit() - CAN ACCEPT BOTH Runnable AND Callable, RETURNS a Future:
	Future<Integer> future = executor.submit(() -> {
		return 10 + 20;
	});

	Integer result = future.get();  //BLOCKS UNTIL RESULT is READY

Shutting DOWN the ExecutorService (IMPORTANT - OFTEN FORGOTTEN, CAUSES RESOURCE LEAKS IF NOT DONE):

	executor.shutdown();              //GRACEFULLY SHUTS DOWN, ALLOWS CURRENTLY RUNNING TASKS to COMPLETE, REJECTS NEW TASKS
	executor.shutdownNow();           //ATTEMPTS to FORCIBLY STOP ALL RUNNING TASKS IMMEDIATELY
	executor.awaitTermination(10, TimeUnit.SECONDS);  //WAITS UP TO the SPECIFIED TIME for SHUTDOWN to COMPLETE

Interview Answer (Short):
"ExecutorService is a higher-level interface for managing and executing threads, solving the problems of manually creating threads - like the high overhead of repeatedly creating new threads, lack of control over concurrent thread count, and no easy way to get results back. It provides thread pooling through factory methods like Executors.newFixedThreadPool(), task submission via execute() and submit(), result handling through Future objects, and proper lifecycle management methods like shutdown() and awaitTermination() to gracefully clean up the thread pool when work is done."
