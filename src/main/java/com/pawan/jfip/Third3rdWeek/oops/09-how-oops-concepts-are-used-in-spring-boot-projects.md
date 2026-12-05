# 09) How OOPs Concepts are used in Spring Boot Projects ?

-> OOPs concepts are not just theory, they form the FOUNDATION of how real Spring Boot projects are designed. Let's connect each OOPs pillar to real Spring Boot usage:

## 1) Encapsulation in Spring Boot Projects

		-> Entity/DTO classes follow Encapsulation strictly - private fields with public getters/setters

## Example

```java
@Entity
public class User {
	@Id
	private Long id;       //private fields
	private String name;
	private String email;

	//public getters & setters (or use Lombok @Data to auto-generate)
}
```

		-> Lombok's @Getter, @Setter, @Data annotations are commonly used in real projects to reduce boilerplate while still following Encapsulation

## 2) Abstraction in Spring Boot Projects

		-> Service Layer design follows Abstraction - we define an Interface (WHAT operations are available) and a separate Implementation class (HOW they are done)

## Example

```java
public interface UserService {              //Abstraction - WHAT
	User saveUser(User user);
	User getUserById(Long id);
}

@Service
public class UserServiceImpl implements UserService {   //Implementation - HOW
	@Override
	public User saveUser(User user) {
		//actual business logic
	}
}
```

		-> Spring Data JPA Repositories are also built on Abstraction - JpaRepository interface defines WHAT operations (save, findById, delete), and Spring provides the implementation automatically at runtime (we never write the implementation ourselves)

## 3) Inheritance in Spring Boot Projects

		-> Used in Entity classes for common fields (Ex: BaseEntity with id, createdDate, updatedDate, extended by all other entities)

## Example

```java
@MappedSuperclass
public abstract class BaseEntity {
	@Id
	@GeneratedValue
	private Long id;
	private LocalDateTime createdDate;
	private LocalDateTime updatedDate;
}

@Entity
public class User extends BaseEntity {
	private String name;
	//inherits id, createdDate, updatedDate from BaseEntity
}
```

		-> Also used in Exception classes (Ex: custom exceptions extending RuntimeException)

## 4) Polymorphism in Spring Boot Projects

		-> Spring IOC container heavily relies on Runtime Polymorphism for Dependency Injection

## Example

```java
@Autowired
private PaymentService paymentService;  //reference type is Interface

//At runtime, Spring injects the ACTUAL implementation (CreditCardPaymentServiceImpl, UpiPaymentServiceImpl etc)
//based on configuration - Dynamic Method Dispatch decides WHICH implementation's method runs
```

		-> @Override is used wherever we implement interface methods or override default behavior (Ex: implementing UserDetailsService in Spring Security)

		-> Method Overloading is commonly seen in Repository/Service methods (Ex: multiple findBy... methods with different parameters in Spring Data JPA)

## 5) Composition (used heavily, more than Inheritance) in Spring Boot Projects

		-> Spring's Dependency Injection is BUILT on the principle of Composition, not Inheritance

## Example

```java
@RestController
public class UserController {

	@Autowired
	private UserService userService;     //Composition - Controller HAS-A UserService

}

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;   //Composition - Service HAS-A Repository
}
```

		-> This is EXACTLY why Spring Core notes emphasized "Strategy Design Pattern" and "Favour Composition over Inheritance" - because Spring's entire IOC/DI mechanism is designed around Composition, allowing different implementations to be injected/swapped easily (Ex: switching MySQL Repository to MongoDB Repository implementation without changing Service/Controller code)

## Summary - Why this matters for interviews:

		-> Interviewers often ask "How have you used OOPs in your project?" and many candidates fail to connect theory to practical usage
		-> The strongest answer connects: Encapsulation (Entity/DTO design) + Abstraction (Service interfaces, Spring Data JPA) + Inheritance (BaseEntity, Exception hierarchy) + Polymorphism (Dependency Injection, method overriding) + Composition (the backbone of Spring's IOC/DI)

## Interview Answer (Short):

"In my Spring Boot projects, I used Encapsulation in Entity and DTO classes with private fields and public getters/setters, Abstraction by separating Service interfaces from their implementations (also seen in Spring Data JPA repositories), Inheritance for common entity fields using a BaseEntity class and for custom exception hierarchies, and Polymorphism extensively through Dependency Injection - where Spring injects the actual implementation at runtime based on the interface reference. Most importantly, Spring's entire IOC/DI mechanism is built on Composition rather than Inheritance, which keeps classes loosely coupled and easily testable - the same principle we follow by injecting Service objects into Controllers and Repository objects into Services using @Autowired."
