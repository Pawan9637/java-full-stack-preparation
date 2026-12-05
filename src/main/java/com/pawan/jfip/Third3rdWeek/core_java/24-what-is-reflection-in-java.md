# 24) What is Reflection in Java ?

-> Reflection is a feature in Java (available in java.lang.reflect package) which allows us to INSPECT and MANIPULATE classes, methods, fields, and constructors AT RUNTIME, even if we don't know their names at COMPILE TIME

-> Using Reflection, we can:

		1) Get class name, package name, superclass info
		2) Get list of methods, fields, constructors of a class
		3) Create object of a class dynamically (even private constructors)
		4) Call methods dynamically (even private methods)
		5) Access/modify field values dynamically (even private fields)

## Example

```java
Class<?> clz = Class.forName("in.ashokit.Student"); //loading class dynamically by name

//creating object dynamically
Object obj = clz.getDeclaredConstructor().newInstance();

//accessing private field dynamically
Field field = clz.getDeclaredField("name");
field.setAccessible(true); //bypass private access modifier
field.set(obj, "John"); //setting value
System.out.println(field.get(obj)); //getting value -> "John"

//calling method dynamically
Method method = clz.getDeclaredMethod("display");
method.setAccessible(true);
method.invoke(obj); //calling method dynamically
```

## Real-time usage of Reflection (Why frameworks use it):

		1) Spring Framework -> uses Reflection internally to create Beans, inject Dependencies (@Autowired), and call methods on Beans dynamically, without us writing "new" keyword anywhere

		2) Hibernate/JPA -> uses Reflection to map database columns to Entity fields dynamically (even private fields), and to create Entity objects

		3) JUnit -> uses Reflection to identify and invoke test methods (@Test annotated methods) dynamically

		4) Jackson/Gson (JSON libraries) -> use Reflection to convert JSON to Java objects and vice versa, by inspecting fields/getters/setters dynamically

		5) Dependency Injection frameworks -> rely heavily on Reflection to wire components together at runtime

## Drawbacks of Reflection:

		1) Performance Overhead -> Reflection operations are slower compared to direct method calls/field access (extra runtime checks)
		2) Breaks Encapsulation -> can access/modify private fields/methods, bypassing access modifiers (security concern)
		3) Less Compile-Time Safety -> errors related to class/method/field names are caught only at RUNTIME, not compile time

## Interview Answer (Short):

"Reflection is a feature in Java that allows us to inspect and manipulate classes, methods, fields and constructors at runtime, even without knowing their names at compile time. It's heavily used internally by frameworks like Spring (for creating beans and dependency injection), Hibernate (for mapping entity fields), and JSON libraries like Jackson (for converting objects to/from JSON) - though it comes with performance overhead and can break encapsulation since it can bypass private access modifiers."
