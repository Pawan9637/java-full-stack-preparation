# 19) What is Serialization ?

-> Serialization is the process of converting a Java Object's state into a Byte Stream, so that it can be:

		1) Saved to a File (persistence)
		2) Sent over a Network (Ex: between two JVMs, microservices communication, RMI)
		3) Stored in a Database (as BLOB)

-> Deserialization is the REVERSE process - converting the Byte Stream BACK into a Java Object

-> To make a class Serializable, it must implement "Serializable" interface (a Marker Interface - has NO methods to implement, just acts as a flag/tag for JVM)

## Example

```java
import java.io.Serializable;

public class Employee implements Serializable {

    private int id;
    private String name;
    //getters & setters
}
```

## Example (Serialization - writing object to file)

```java
Employee emp = new Employee(1, "John");

FileOutputStream fos = new FileOutputStream("employee.ser");
ObjectOutputStream oos = new ObjectOutputStream(fos);

oos.writeObject(emp); //object converted to byte stream and written to file
oos.close();
```

## Example (Deserialization - reading object back from file)

```java
FileInputStream fis = new FileInputStream("employee.ser");
ObjectInputStream ois = new ObjectInputStream(fis);

Employee emp = (Employee) ois.readObject(); //byte stream converted back to object
ois.close();
```

## Important Concept: serialVersionUID

-> A unique identifier (long value) used to verify that the Sender and Receiver of a serialized object have COMPATIBLE versions of the class

## Example

```java
private static final long serialVersionUID = 1L;
```

-> If serialVersionUID doesn't match during deserialization (Ex: class structure changed on one side), it throws "InvalidClassException"

### Note: If we don't explicitly define serialVersionUID, JVM generates one automatically based on class structure - but this is RISKY because even a small change in class can change the auto-generated UID, causing deserialization failures. So it's a best practice to explicitly define it

## Interview Answer (Short):

"Serialization is the process of converting a Java object's state into a byte stream so it can be persisted to a file, sent over a network, or stored in a database, and Deserialization is the reverse process. To make a class serializable, it must implement the Serializable marker interface. We also define a serialVersionUID to ensure version compatibility between the serialized and deserialized class structure, avoiding InvalidClassException."
