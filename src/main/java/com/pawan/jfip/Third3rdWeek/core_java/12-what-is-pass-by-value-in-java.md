# 12) What is Pass By Value in Java ?

-> Java is ALWAYS "Pass by Value" - there is no "Pass by Reference" in Java (this is a commonly misunderstood concept)

-> But the confusion happens because of HOW "value" is interpreted for primitives vs objects

## For Primitive Data Types:

		-> The ACTUAL VALUE is copied and passed to the method
		-> Changes made to the parameter inside method do NOT affect the original variable

## Example

```java
void changeValue(int x) {
    x = 100; //only local copy changes
}

int a = 10;
changeValue(a);
System.out.println(a); //still 10 (unchanged)
```

## For Objects:

		-> The VALUE OF THE REFERENCE (memory address/pointer) is copied and passed to the method, NOT the actual object
		-> Since the reference COPY still points to the SAME object in Heap, changes made to the object's INTERNAL STATE (fields) through that reference WILL reflect outside the method
		-> BUT, if we reassign the reference parameter itself to a NEW object inside the method, that change is local only and does NOT affect the original reference

## Example (modifying object state - reflects outside)

```java
void changeName(Student s) {
    s.name = "Changed"; //modifying the SAME object's field via copied reference
}

Student s1 = new Student();
s1.name = "Original";
changeName(s1);
System.out.println(s1.name); //prints "Changed" (object state modified)
```

## Example (reassigning reference - does NOT reflect outside)

```java
void changeReference(Student s) {
    s = new Student(); //s now points to a NEW object, only locally
    s.name = "New Student";
}

Student s1 = new Student();
s1.name = "Original";
changeReference(s1);
System.out.println(s1.name); //still prints "Original" (s1 reference unchanged)
```

### Note: This is why people confuse it with "Pass by Reference", but technically it is "Pass by Value" of the reference itself, not "Pass by Reference"

## Interview Answer (Short):

"Java is strictly Pass by Value, never Pass by Reference. For primitives, the actual value is copied, so changes inside the method don't affect the original variable. For objects, the value of the reference (memory address) is copied, so modifying the object's fields through that copied reference does affect the original object's state, but reassigning the parameter to a completely new object inside the method does not affect the original reference outside the method."
