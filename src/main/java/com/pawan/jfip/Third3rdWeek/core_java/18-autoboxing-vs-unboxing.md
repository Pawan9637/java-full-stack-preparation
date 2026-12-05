# 18) Autoboxing Vs Unboxing

## Autoboxing

-> The AUTOMATIC conversion of a Primitive value into its corresponding Wrapper class Object, done implicitly by the Java Compiler

## Example

```java
int x = 10;
Integer obj = x; //Autoboxing -> compiler internally converts this to: Integer obj = Integer.valueOf(x);
```

-> Commonly happens when:

		1) Assigning primitive to Wrapper type variable
		2) Adding primitive value to a Collection

## Example

```java
List<Integer> list = new ArrayList<>();
list.add(10); //primitive int 10 autoboxed into Integer object before adding to list
```

## Unboxing

-> The AUTOMATIC conversion of a Wrapper class Object back into its corresponding Primitive value, done implicitly by the compiler

## Example

```java
Integer obj = 100;
int x = obj; //Unboxing -> compiler internally converts this to: int x = obj.intValue();
```

-> Commonly happens when:

		1) Assigning Wrapper object to primitive variable
		2) Performing arithmetic operations on Wrapper objects

## Example

```java
Integer a = 10;
Integer b = 20;
int sum = a + b; //both a and b are unboxed to int before addition
```

### Note (Important Pitfall): Autoboxing/Unboxing can cause NullPointerException if we try to UNBOX a null Wrapper object

## Example

```java
Integer obj = null;
int x = obj; //throws NullPointerException (trying to unbox null)
```

### Note (Performance pitfall): Autoboxing/Unboxing happening repeatedly inside loops can cause unnecessary object creation, affecting performance - should be avoided in performance-critical code (use primitive arrays/collections like IntStream where possible)

## Interview Answer (Short):

"Autoboxing is the automatic conversion of a primitive value into its corresponding Wrapper object (Ex: int to Integer), done implicitly by the compiler, commonly seen when adding primitives to Collections. Unboxing is the reverse - automatic conversion of a Wrapper object back to its primitive value. A common pitfall is that unboxing a null Wrapper object throws NullPointerException, and repeated autoboxing/unboxing in loops can hurt performance due to unnecessary object creation."
