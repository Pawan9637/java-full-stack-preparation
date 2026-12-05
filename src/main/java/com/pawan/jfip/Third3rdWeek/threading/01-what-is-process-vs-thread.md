# 01) What is Process Vs Thread ?

Process

	-> A Process is an INDEPENDENT, SELF-CONTAINED EXECUTING PROGRAM that runs in its OWN SEPARATE MEMORY SPACE

	-> Each Process has its OWN ALLOCATED memory (Heap, Stack, Code, Data segments) - COMPLETELY ISOLATED from OTHER processes

	-> Communication BETWEEN processes (IPC - Inter-Process Communication) is EXPENSIVE/COMPLEX (Ex: using Sockets, Pipes, Shared Memory mechanisms)

	-> CREATING a NEW process is a HEAVY-WEIGHT operation (OS needs to ALLOCATE SEPARATE memory, RESOURCES)

	-> If ONE Process CRASHES, it does NOT affect OTHER Processes (ISOLATION provides STABILITY)

	Ex:: Opening a Web Browser, a Word Processor, and a Music Player -> EACH is a SEPARATE Process, RUNNING INDEPENDENTLY

Thread

	-> A Thread is a LIGHTWEIGHT SUB-UNIT of a Process - it's the SMALLEST UNIT of EXECUTION WITHIN a Process

	-> MULTIPLE Threads WITHIN the SAME Process SHARE the SAME MEMORY SPACE (Heap, Code, Data segments) - EXCEPT each Thread has its OWN SEPARATE Stack (for METHOD calls, LOCAL variables) and PC Register

	-> Communication BETWEEN Threads (WITHIN the SAME process) is EASY and FAST (they SHARE the SAME memory, can DIRECTLY access SHARED objects/variables)

	-> CREATING a NEW Thread is a LIGHT-WEIGHT operation COMPARED to creating a NEW Process (MUCH FASTER, LESS resource OVERHEAD)

	-> If ONE Thread CRASHES (UNCAUGHT exception), it CAN potentially AFFECT the ENTIRE Process (DEPENDING on HOW it's HANDLED) - LESS ISOLATED than Processes

	Ex:: WITHIN a SINGLE Java Application (ONE Process), we might have MULTIPLE Threads RUNNING CONCURRENTLY - ONE Thread HANDLING a USER request, ANOTHER Thread RUNNING a BACKGROUND scheduled task, ANOTHER Thread HANDLING Garbage Collection

Quick Comparison Summary:

		-> Process: INDEPENDENT, SEPARATE memory, HEAVY-WEIGHT, ISOLATED (crash doesn't affect OTHERS), EXPENSIVE communication

		-> Thread: SUB-UNIT of a Process, SHARED memory (mostly), LIGHT-WEIGHT, LESS isolated, EASY/FAST communication (SHARED state)

Interview Answer (Short):
"A Process is an independent, self-contained executing program with its own separate memory space, 
making it heavy-weight to create and isolated from other processes. A Thread is a lightweight sub-unit of execution within a Process, where multiple threads share the same memory space (except for their own stack and PC register), making thread creation faster and inter-thread communication easier, but also making threads less isolated from each other compared to separate processes."
