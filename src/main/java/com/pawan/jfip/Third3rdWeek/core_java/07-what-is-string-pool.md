# 07) What is String Pool ?

-> String Pool (also called String Constant Pool / String Intern Pool) is a special memory area inside Heap memory where Java stores String literals

-> When we create a String using String literal syntax (double quotes), JVM first checks if an identical String already exists in the String Pool

		1) If YES -> returns reference to the existing String (no new object created)
		2) If NO  -> creates a new String in the Pool and returns its reference

## Example

```java
String s1 = "Hello";  //creates "Hello" in String Pool
String s2 = "Hello";  //reuses same "Hello" from Pool, no new object created

System.out.println(s1 == s2); //true (both point to SAME object in Pool)
```

-> But if we create String using "new" keyword, it always creates a NEW object in Heap (NOT in String Pool, normal Heap area), even if same value exists in Pool

## Example

```java
String s3 = new String("Hello"); //creates a NEW object in Heap (outside pool)

System.out.println(s1 == s3); //false (different objects)
System.out.println(s1.equals(s3)); //true (same value, content comparison)
```

-> We can manually move a "new String" object into String Pool using intern() method

## Example

```java
String s4 = s3.intern();

System.out.println(s1 == s4); //true (now both refer to pooled object)
```

## Why does Java have String Pool ?

		1) Memory Optimization -> avoids creating duplicate String objects with same value, saves memory
		2) Performance -> comparing/reusing pooled strings is faster

## Interview Answer (Short):

"String Pool is a special area in Heap memory where Java stores String literals to avoid creating duplicate objects with the same value. When we create a String using double-quote literal syntax, JVM checks the pool first and reuses an existing object if available; but using the 'new' keyword always creates a new object outside the pool. This mechanism saves memory and improves performance because of string reuse."
