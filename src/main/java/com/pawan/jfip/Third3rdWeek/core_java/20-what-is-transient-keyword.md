# 20) What is transient Keyword ?

-> transient is a keyword used on instance variables to EXCLUDE them from the Serialization process

-> When an object is serialized, ALL its non-transient instance variables are converted into byte stream. But fields marked as "transient" are SKIPPED/IGNORED during serialization

-> After deserialization, transient fields will have their DEFAULT values (0 for int, null for objects, false for boolean etc), NOT the original value that was set before serialization

## Why do we need transient ?

		1) Sensitive Data -> Fields like password, credit card number etc shouldn't be serialized/saved into a file or sent over network for security reasons

		2) Non-Serializable Fields -> If a field's class doesn't implement Serializable, and we try to serialize the containing object, it will throw "NotSerializableException" UNLESS we mark that field as transient

		3) Derived/Calculated Fields -> Fields whose value can be recalculated/derived from other fields don't need to be serialized (saves space)

## Example

```java
public class User implements Serializable {

    private String username;
    private transient String password; //will NOT be serialized

    //getters & setters
}

User user = new User();
user.username = "john123";
user.password = "secret123";

//after serialization and deserialization:

System.out.println(user.username); //prints "john123" (serialized properly)
System.out.println(user.password); //prints "null" (transient field, not serialized, gets default value)
```

## Interview Answer (Short):

"transient keyword is used on instance variables to exclude them from the serialization process. After an object is deserialized, transient fields get their default values (null, 0, false) instead of the original value. We use transient for sensitive data like passwords that shouldn't be persisted/transmitted, for fields whose class is not serializable, or for derived fields that can be recalculated and don't need to be stored."
