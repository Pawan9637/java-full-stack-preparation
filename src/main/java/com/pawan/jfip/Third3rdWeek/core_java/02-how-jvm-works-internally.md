# 02) How JVM works internally ?

-> When we run a Java program, it goes through the following stages:

## 1) Compilation

		-> javac compiler converts .java file into .class file (Bytecode)
		-> Bytecode is platform-independent (this is how Java achieves "Write Once, Run Anywhere")

## 2) Class Loading (ClassLoader Subsystem)

		-> JVM's ClassLoader loads the .class file into memory
		-> 3 types of ClassLoaders work in a hierarchy:

				Bootstrap ClassLoader -> loads core Java classes (java.lang, java.util etc)
				Extension ClassLoader -> loads classes from ext directory
				Application ClassLoader -> loads classes from application classpath

## 3) Bytecode Verification

		-> JVM's Bytecode Verifier checks if the bytecode is valid and doesn't violate security/access rules

## 4) Execution Engine

		-> Converts bytecode into machine code and executes it
		-> Execution Engine has 2 components:

				1) Interpreter -> reads and executes bytecode line by line (slower for repeated execution)
				2) JIT Compiler (Just-In-Time) -> compiles frequently executed bytecode into native machine code, caches it for reuse (faster for repeated calls)

## 5) Runtime Data Areas (Memory Areas managed by JVM)

		1) Method Area     -> stores class level data (metadata, static variables, method code)
		2) Heap Area       -> stores objects (shared across all threads)
		3) Stack Area      -> stores method call frames, local variables (one stack per thread)
		4) PC Register     -> stores address of currently executing instruction (per thread)
		5) Native Method Stack -> for native (non-Java, like C/C++) method calls

## 6) Garbage Collector

		-> Runs in background and removes unused/unreachable objects from Heap memory automatically

### Note: This is why Java is called "Platform Independent" - because we compile once into Bytecode, and JVM (platform specific) takes care of running it on any OS

## Interview Answer (Short):

"JVM internally works through ClassLoader Subsystem (loading classes), Bytecode Verifier (validating bytecode), Execution Engine (Interpreter + JIT Compiler to execute bytecode), and Runtime Data Areas like Method Area, Heap, Stack, PC Register for memory management - along with Garbage Collector running in background to clean up unused objects from Heap memory."
