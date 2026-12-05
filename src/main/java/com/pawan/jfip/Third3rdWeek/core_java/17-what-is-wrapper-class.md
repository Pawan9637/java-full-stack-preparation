# 17) What is Wrapper Class ?

-> Java has 8 Primitive Data types: byte, short, int, long, float, double, char, boolean

-> Primitives are NOT Objects, they don't have methods, and they cannot be used in places where Objects are required (Ex: Collections like ArrayList, HashMap require Objects, not primitives)

=> To overcome this limitation, Java provides "Wrapper Classes" - one corresponding class for EACH primitive type, which "wraps" the primitive value into an Object

## List of Wrapper Classes:

		Primitive  -> Wrapper Class
		byte       -> Byte
		short      -> Short
		int        -> Integer
		long       -> Long
		float      -> Float
		double     -> Double
		char       -> Character
		boolean    -> Boolean

## Example

```java
int x = 10;            //primitive
Integer obj = 10;       //wrapper class object (autoboxing happens here)

Integer obj2 = new Integer(20); //explicit object creation (deprecated since Java 9, use valueOf() instead)
Integer obj3 = Integer.valueOf(20); //recommended way
```

## Why do we need Wrapper Classes ?

		1) To use primitive values in Collections (ArrayList<Integer>, HashMap<String, Integer> etc) - Collections only work with Objects, not primitives

		2) To use utility methods provided by Wrapper classes (Ex: Integer.parseInt(), Integer.MAX_VALUE, Integer.compare())

		3) To allow primitive values to hold "null" (a primitive int can never be null, but Integer object can be null)

		4) Required for Generics (Ex: List<int> is NOT valid, List<Integer> is valid)

## Interview Answer (Short):

"Wrapper classes provide an Object representation for each of the 8 primitive data types (Ex: Integer for int, Character for char), which is needed because primitives cannot be used directly in Collections, Generics, or wherever an Object is required. Wrapper classes also provide useful utility methods and constants, and allow representing absence of value using null, which primitives cannot do."
