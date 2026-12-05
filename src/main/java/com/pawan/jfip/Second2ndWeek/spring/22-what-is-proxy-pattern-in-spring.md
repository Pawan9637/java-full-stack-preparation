# What is Proxy Pattern in Spring

---------------------------------------------------------------------------------------------
22) What is Proxy Pattern in Spring ?
---------------------------------------------------------------------------------------------

-> Proxy Pattern is a Structural Design Pattern

-> In this pattern, instead of giving direct access to the actual object, we provide a "Proxy" (substitute/wrapper) object

-> Client interacts with Proxy object, and Proxy object internally delegates the call to the actual (real) object

-> Proxy can add extra logic (like logging, security checks, transaction handling) before/after delegating the call to actual object, WITHOUT modifying the actual object's code

=> Spring uses Proxy Pattern heavily for implementing AOP features like:

		1) @Transactional (Transaction Management)
		2) @Async (Asynchronous method execution)
		3) @Cacheable (Caching)
		4) Security checks (@Secured, @PreAuthorize)

-> Spring creates Proxy objects in 2 ways:

1) JDK Dynamic Proxy

		-> Used when the target class implements an Interface
		-> Proxy class implements the same interface

2) CGLIB Proxy

		-> Used when the target class does NOT implement any Interface
		-> Proxy class extends the target class

Ex (Conceptual)::

	Client --> calls method() on Proxy object
				 |
				 |--> Proxy adds extra logic (e.g. start transaction)
				 |--> Proxy calls actual object's method()
				 |--> Proxy adds extra logic (e.g. commit/rollback)
				 |
				 --> returns result to Client

Note: This is exactly how @Transactional works internally - the proxy adds transaction start/commit/rollback logic around the actual business method

Interview Answer (Short):
"Proxy Pattern is a structural design pattern where a proxy/wrapper object is created around the actual object. The client interacts with this proxy, which adds extra logic (like transaction management, logging, security) before and after delegating the call to the real object - without changing the real object's code. Spring uses this pattern (via JDK Dynamic Proxy or CGLIB Proxy) to implement features like @Transactional, @Async, @Cacheable."
