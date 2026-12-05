# 06) What is Memory Leak in Java ?

-> Even though Java has automatic Garbage Collection, Memory Leaks can still happen

-> Memory Leak occurs when objects are NO LONGER NEEDED by the application, but they are still REACHABLE (referenced) by some live part of the code, so Garbage Collector CANNOT remove them

-> Over time, these unused-but-referenced objects accumulate in Heap memory, eventually causing "OutOfMemoryError"

## Common Causes of Memory Leak in Java:

### 1) Static Fields holding object references

		-> Static variables live for the entire application lifecycle, if they hold references to large objects/collections unnecessarily, those objects never get garbage collected

		Example::
			public class Cache {
				static List<Object> cacheList = new ArrayList<>(); //keeps growing, never cleared
			}

### 2) Unclosed Resources

		-> Forgetting to close Database Connections, Streams, Sockets etc

		Example::
			Connection con = dataSource.getConnection();
			//if not closed properly (no try-with-resources / finally block), connection leaks

### 3) Improper equals() and hashCode() implementation in HashMap/HashSet keys

		-> Can cause duplicate objects to keep accumulating instead of being properly identified/removed

### 4) Inner Class holding reference to Outer Class

		-> Non-static inner classes hold implicit reference to outer class instance, which can prevent outer object from being garbage collected

### 5) Listeners and Callbacks not unregistered

		-> Ex: Event listeners registered but never removed, keeps the registered object alive forever

### 6) ThreadLocal variables not removed

		-> If not cleaned up properly, can cause leaks especially in thread pool environments (web servers)

## Solution / Best Practices:

		1) Always close resources using try-with-resources
		2) Avoid unnecessary static collections, or clear them periodically
		3) Use Weak References (WeakHashMap) for cache-like use cases where appropriate
		4) Use Profiling Tools (Ex: JProfiler, VisualVM, Eclipse MAT) to detect memory leaks in production

## Interview Answer (Short):

"A Memory Leak in Java happens when objects that are no longer needed are still referenced somewhere in the live application (Ex: static collections, unclosed resources, unregistered listeners), preventing the Garbage Collector from reclaiming that memory. Over time, this leads to OutOfMemoryError. Common causes include static fields holding references, unclosed DB connections/streams, and improperly managed listeners - we use tools like VisualVM or Eclipse MAT to detect and fix these in real projects."
