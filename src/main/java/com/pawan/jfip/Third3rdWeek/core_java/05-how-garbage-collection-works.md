# 05) How Garbage Collection works ?

-> Garbage Collection works based on the principle: "An object is eligible for GC if it is no longer reachable from any live thread or static reference"

-> JVM Heap memory is divided into different Generations for efficient garbage collection:

## 1) Young Generation

		-> Newly created objects are stored here first
		-> Divided into:
				Eden Space    -> new objects created here
				Survivor Space (S0, S1) -> objects that survive GC in Eden are moved here

## 2) Old Generation (Tenured Generation)

		-> Objects that survive multiple GC cycles in Young Generation are promoted (moved) here
		-> Stores long-lived objects

## 3) Metaspace (earlier called PermGen in Java 7 and before)

		-> Stores class metadata, method information (not objects)

-> Types of Garbage Collection processes:

### 1) Minor GC

		-> Cleans up Young Generation (Eden + Survivor spaces)
		-> Happens frequently, relatively fast

### 2) Major GC / Full GC

		-> Cleans up Old Generation (and usually entire heap)
		-> Happens less frequently, but takes more time (can cause application pause - "GC Pause")

-> GC Algorithm (General steps):

		1) Mark    -> GC identifies which objects are still reachable (live) and which are unreachable (garbage)
		2) Sweep   -> GC removes the unreachable objects from memory
		3) Compact -> GC compacts/rearranges remaining objects to remove fragmentation (optional, depends on GC algorithm)

-> Types of GC Algorithms available in JVM:

		1) Serial GC      -> single thread, suitable for small applications
		2) Parallel GC     -> multiple threads, suitable for multi-core systems (default in older Java versions)
		3) CMS (Concurrent Mark Sweep) -> reduces pause time (deprecated in newer versions)
		4) G1 GC (Garbage First) -> default GC from Java 9 onwards, balances throughput and pause time
		5) ZGC / Shenandoah -> low-latency GC algorithms for very large heaps (modern Java versions)

## Interview Answer (Short):

"Garbage Collection works by dividing Heap memory into Young Generation (Eden + Survivor spaces) and Old Generation. New objects are created in Eden, and objects surviving multiple GC cycles get promoted to Old Generation. GC follows a Mark-Sweep-Compact algorithm - marking live/reachable objects, sweeping away unreachable ones, and compacting memory. Minor GC cleans Young Generation frequently, while Major/Full GC cleans Old Generation less frequently but takes longer. Modern JVMs use G1 GC by default, with ZGC/Shenandoah available for low-latency requirements."
