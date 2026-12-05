# 02) What is Encapsulation ?

-> Encapsulation means WRAPPING the data (variables) and the code that operates on that data (methods) TOGETHER as a SINGLE UNIT (class)

-> It also means HIDING the internal implementation details/data of a class from outside world, and exposing only what is necessary through PUBLIC methods (getters/setters)

-> Achieved in Java using:

		1) Declaring instance variables as "private" (restricting direct access from outside the class)
		2) Providing "public" getter and setter methods to access/modify those private variables (controlled access)

## Example

```java
public class Student {

	private String name;   //data hidden (private)
	private int age;

	public String getName() {     //controlled access (getter)
		return name;
	}

	public void setName(String name) {   //controlled access (setter)
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (age > 0) {              //we can add VALIDATION logic here
			this.age = age;
		} else {
			System.out.println("Invalid age");
		}
	}
}

Student s = new Student();
s.setAge(25);          //controlled, validated access
// s.age = -5;          //NOT possible directly, since 'age' is private (compile error)
```

## Why is Encapsulation important ?

		1) Data Hiding/Security -> internal data is protected from unauthorized/direct access and modification

		2) Validation Control -> we can add validation logic inside setter methods before actually updating the value (Ex: age cannot be negative)

		3) Flexibility -> we can change the internal implementation (Ex: how age is stored/calculated) without affecting the code that uses the class (as long as public method signatures remain same)

		4) Increases Maintainability -> changes are localized within the class

### Note: Encapsulation is the foundation/base for the other OOPs concepts. A "JavaBean" class (with private fields + public getters/setters + no-arg constructor) is the most common real-world example of Encapsulation

## Interview Answer (Short):

"Encapsulation is the process of wrapping data and the methods that operate on that data into a single unit (class), and hiding the internal implementation details from outside access. In Java, we achieve this by declaring instance variables as private and exposing them through public getter and setter methods, which also allows us to add validation logic and protects the internal state of the object from unauthorized direct access."
