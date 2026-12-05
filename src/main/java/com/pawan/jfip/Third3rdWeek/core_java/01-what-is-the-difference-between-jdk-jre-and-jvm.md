# 01) What is the difference between JDK, JRE and JVM ?

## JVM (Java Virtual Machine)

-> JVM is an abstract machine / specification which provides runtime environment to execute Java Bytecode
-> JVM is platform dependent (different implementation for Windows, Linux, Mac)
-> JVM is responsible for:

		1) Loading class files (.class)
		2) Verifying bytecode
		3) Executing bytecode
		4) Memory Management (Heap, Stack)
		5) Garbage Collection

-> JVM does NOT understand Java source code (.java) directly, it only understands Bytecode (.class)

## JRE (Java Runtime Environment)

-> JRE = JVM + Library Classes (Java API classes like java.lang, java.util etc)
-> JRE provides everything required to RUN a Java application
-> JRE does NOT contain development tools (no compiler)
-> If we only want to RUN a Java application (not develop), JRE is enough

## JDK (Java Development Kit)

-> JDK = JRE + Development Tools (compiler - javac, debugger, javadoc, jar tool etc)
-> JDK is required to DEVELOP and RUN Java applications
-> JDK contains everything (JVM + JRE + Development tools)

### Note: Relationship --> JDK contains JRE, JRE contains JVM

		JDK = JRE + Development Tools
		JRE = JVM + Library Classes

## Interview Answer (Short):

"JVM is the runtime engine which executes Java bytecode and is platform dependent. JRE is JVM plus the library classes required to run a Java application. JDK is JRE plus development tools like the compiler (javac) and debugger, required to develop and compile Java applications. So JDK contains JRE, and JRE contains JVM."
