# Constructor Injection Vs Setter Injection

---------------------------------------------------------------------------------------------
06) Constructor Injection Vs Setter Injection
---------------------------------------------------------------------------------------------

Constructor Injection
	-> Dependencies are injected at the time of object creation using constructor
	-> Mandatory dependencies should be provided using Constructor Injection
	-> Once object is created, dependency cannot be changed (good for immutability)
	-> If we have multiple dependencies, constructor becomes lengthy
	-> Uses <constructor-arg/> tag in XML

Setter Injection
	-> Dependencies are injected after object creation using setter methods
	-> Optional dependencies should be provided using Setter Injection
	-> Dependency can be changed/re-injected anytime after object creation
	-> More readable when we have many optional dependencies
	-> Uses <property/> tag in XML

-> If we configure both Setter and Constructor Injection for the same variable, Setter Injection will override Constructor Injection

		(because constructor executes first to initialize the variable, then setter executes and re-initializes it)

Note: As a best practice -> use Constructor Injection for mandatory dependencies and Setter Injection for optional dependencies

Interview Answer (Short):
"Constructor Injection is used for mandatory dependencies and injects them at object creation time, making the object immutable. Setter Injection is used for optional dependencies and allows changing the dependency even after object creation. If both are configured for the same property, Setter Injection overrides Constructor Injection."
