# 23) What is Enum in Java ?

-> Enum (Enumeration) is a special data type introduced in Java 5, used to define a FIXED set of CONSTANTS

-> Used when we know all the POSSIBLE values for a variable in advance and they don't change (Ex: Days of week, Status of an order, Directions)

## Example

```java
public enum Status {
    PENDING, APPROVED, REJECTED, CANCELLED
}

Status orderStatus = Status.APPROVED;

if (orderStatus == Status.APPROVED) {
    System.out.println("Order is approved");
}
```

## Why use Enum instead of plain String/int constants ?

		1) Type Safety -> Compiler ensures only VALID enum values can be assigned (Ex: cannot assign "INVALID_STATUS" string by mistake)
		2) Avoids "Magic Numbers/Strings" -> more readable code compared to using int codes (0, 1, 2) or random strings
		3) Can have Fields, Constructors, Methods -> Enum is NOT just a list of constants, it's actually a special CLASS in Java
		4) Works well with switch statements

## Enum with Fields and Constructor (Advanced usage)

```java
public enum Status {

    PENDING(1, "Order is Pending"),
    APPROVED(2, "Order is Approved"),
    REJECTED(3, "Order is Rejected");

    private int code;
    private String description;

    Status(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}

Status s = Status.APPROVED;
System.out.println(s.getCode());        //2
System.out.println(s.getDescription()); //Order is Approved
```

## Important Points about Enum:

		1) Every Enum implicitly extends "java.lang.Enum" class (so it CANNOT extend any other class, since Java doesn't support multiple inheritance)
		2) Enum CAN implement Interfaces
		3) Enum constants are implicitly "public static final" (constants)
		4) We can use Enum in switch statements directly
		5) values() method -> returns array of all enum constants
		6) ordinal() method -> returns the index/position of the enum constant (0-based)
		7) valueOf() method -> converts String to corresponding Enum constant

## Interview Answer (Short):

"Enum is a special data type used to define a fixed set of constants, providing type safety and avoiding magic numbers/strings in code. Internally, every Enum implicitly extends java.lang.Enum class and is actually a special kind of class, which means it can have fields, constructors and methods, and can implement interfaces - making it more powerful than plain constants while still being type-safe and switch-statement friendly."
