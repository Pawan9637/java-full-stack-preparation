# 03) Advantages of Lambda Expression

-> Lambda Expressions provide several REAL advantages over traditional Anonymous Inner Class approach:

1) Reduces Boilerplate Code (Conciseness)

		-> No need to write class name, method name, access modifiers, return type, etc - just the LOGIC itself

		Ex (Anonymous Class - 5 lines)::
			Runnable r = new Runnable() {
				public void run() {
					System.out.println("Running");
				}
			};

		Ex (Lambda - 1 line)::
			Runnable r = () -> System.out.println("Running");

2) Improves Code Readability

		-> Less ceremony/syntax noise, the ACTUAL LOGIC stands out clearly

3) Enables Functional Programming Style

		-> Allows passing BEHAVIOR (functions) as ARGUMENTS to methods (something traditional Java struggled with before Java 8), supports "Functions as First-Class Citizens"

4) Supports Parallel Processing (in combination with Stream API)

		-> Lambda + Stream API together make it EASY to write code that can be EASILY parallelized (Ex: parallelStream())

5) Better Performance (in SOME cases)

		-> Lambda Expressions are implemented USING "invokedynamic" bytecode instruction internally (NOT through Anonymous Inner Class generation), which can be MORE EFFICIENT than creating a SEPARATE .class file for each Anonymous Inner Class (JVM can OPTIMIZE this better)

6) No "this" reference Confusion

		-> Inside a Lambda Expression, "this" refers to the ENCLOSING class instance (NOT the lambda itself), UNLIKE Anonymous Inner Class where "this" refers to the Anonymous class instance itself - this avoids a COMMON source of confusion/bugs

7) Encourages Writing SMALLER, REUSABLE pieces of logic

		-> Naturally encourages breaking down logic into SMALL, FOCUSED Lambda expressions, which can be STORED in variables and REUSED across multiple places

Interview Answer (Short):
"Lambda Expressions reduce boilerplate code significantly compared to Anonymous Inner Classes, improve code readability, and enable functional programming where behavior can be passed as arguments to methods. They also work seamlessly with Stream API for declarative and parallel processing, and internally use the invokedynamic bytecode instruction rather than generating a separate class file like Anonymous Inner Classes, which can offer better performance and avoids the 'this' reference confusion common with Anonymous Inner Classes."
