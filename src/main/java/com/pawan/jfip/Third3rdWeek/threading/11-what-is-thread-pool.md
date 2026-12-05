# 11) What is Thread Pool ?

-> A Thread Pool is a COLLECTION/GROUP of PRE-CREATED, REUSABLE Worker THREADS, MAINTAINED and MANAGED by an ExecutorService, USED to EXECUTE MULTIPLE TASKS WITHOUT the OVERHEAD of CREATING a NEW Thread for EACH and EVERY TASK

-> HOW it WORKS (Conceptually):

		1) a FIXED (OR DYNAMICALLY MANAGED) NUMBER of Threads are CREATED UPFRONT, and KEPT ALIVE/IDLE, WAITING for WORK
		2) WHEN a NEW Task is SUBMITTED, an AVAILABLE (IDLE) Thread from the POOL PICKS UP the Task and EXECUTES it
		3) ONCE the Task COMPLETES, the Thread DOESN'T DIE -> it GOES BACK to the POOL, BECOMING AVAILABLE for the NEXT Task
		4) IF ALL Threads in the POOL are CURRENTLY BUSY, NEW TASKS WAIT in a QUEUE UNTIL a Thread BECOMES AVAILABLE

Why use a Thread Pool INSTEAD of CREATING a NEW Thread PER Task ?

		1) PERFORMANCE -> AVOIDS the OVERHEAD of REPEATEDLY CREATING and DESTROYING Threads (Thread CREATION is an EXPENSIVE OPERATING SYSTEM-LEVEL OPERATION)

		2) RESOURCE Management/Control -> LIMITS the MAXIMUM NUMBER of CONCURRENTLY RUNNING Threads, PREVENTING the APPLICATION from EXHAUSTING SYSTEM RESOURCES (MEMORY, CPU) IF a HUGE NUMBER of TASKS are SUBMITTED SUDDENLY (Ex: a SPIKE in INCOMING WEB REQUESTS)

		3) IMPROVED Response Time -> SINCE Threads are ALREADY CREATED and WAITING, TASKS can START EXECUTING IMMEDIATELY (NO NEED to WAIT for a NEW Thread to be CREATED FIRST)

Different TYPES of Thread Pools (via "Executors" FACTORY Class):

1) FixedThreadPool

		-> a FIXED NUMBER of Threads (NEVER GROWS BEYOND the SPECIFIED COUNT)
		-> ADDITIONAL TASKS (BEYOND the POOL SIZE) WAIT in an UNBOUNDED QUEUE
		-> Use WHEN: we WANT to LIMIT RESOURCE USAGE to a KNOWN, FIXED NUMBER of CONCURRENT Threads

		Ex:: ExecutorService pool = Executors.newFixedThreadPool(10);

2) CachedThreadPool

		-> CREATES NEW Threads AS NEEDED, REUSES PREVIOUSLY CREATED (IDLE) Threads WHEN AVAILABLE
		-> NO UPPER LIMIT on the NUMBER of Threads (POTENTIALLY UNBOUNDED - RISK of RESOURCE EXHAUSTION if TOO MANY TASKS are SUBMITTED)
		-> IDLE Threads are TERMINATED AFTER 60 SECONDS of INACTIVITY
		-> Use WHEN: WORKLOAD is UNPREDICTABLE, and TASKS are SHORT-LIVED (USE WITH CAUTION in PRODUCTION, due to UNBOUNDED NATURE)

		Ex:: ExecutorService pool = Executors.newCachedThreadPool();

3) SingleThreadExecutor

		-> ONLY ONE Thread, PROCESSES TASKS SEQUENTIALLY, ONE AFTER ANOTHER (in ORDER they were SUBMITTED)
		-> Use WHEN: we NEED GUARANTEED SEQUENTIAL EXECUTION of TASKS, BUT STILL WANT ASYNCHRONOUS EXECUTION (away FROM the MAIN Thread)

		Ex:: ExecutorService pool = Executors.newSingleThreadExecutor();

4) ScheduledThreadPool

		-> Used for SCHEDULING TASKS to RUN AFTER a DELAY, OR PERIODICALLY/REPEATEDLY at FIXED INTERVALS

		Ex::
			ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
			scheduler.scheduleAtFixedRate(() -> System.out.println("Running EVERY 5 seconds"), 0, 5, TimeUnit.SECONDS);

Real-time Use Cases:

		1) WEB SERVERS (Ex: TOMCAT) -> USE Thread Pools to HANDLE INCOMING HTTP REQUESTS, EACH REQUEST PROCESSED by a Thread FROM the POOL, INSTEAD of CREATING a NEW Thread PER REQUEST
		2) BATCH PROCESSING -> PROCESSING a LARGE NUMBER of INDEPENDENT TASKS (Ex: SENDING BULK EMAILS, PROCESSING MULTIPLE FILES) USING a FIXED Thread Pool to CONTROL CONCURRENCY
		3) SCHEDULED/PERIODIC TASKS -> RUNNING CLEANUP JOBS, HEALTH-CHECK Pings, CACHE REFRESH OPERATIONS at REGULAR INTERVALS

Interview Answer (Short):
"A Thread Pool is a collection of pre-created, reusable worker threads managed by an ExecutorService, used to execute multiple tasks without the overhead of creating a new thread for every single task. It improves performance by reusing existing threads, controls resource usage by limiting the maximum number of concurrent threads, and improves response time since threads are already available when tasks arrive. Java provides different pool types via the Executors factory class - FixedThreadPool for a fixed number of threads, CachedThreadPool for dynamically growing/shrinking pools, SingleThreadExecutor for sequential async execution, and ScheduledThreadPool for periodic or delayed task execution."
