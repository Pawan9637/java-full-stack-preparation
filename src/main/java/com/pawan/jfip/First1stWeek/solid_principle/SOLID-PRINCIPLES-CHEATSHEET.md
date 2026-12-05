# 🎯 SOLID Principles - Complete Interview Cheatsheet (20 Questions)

---

## 🔥 QUICK REFERENCE

### SOLID Full Form
| Letter | Principle | One-Line Definition |
|--------|-----------|---------------------|
| **S** | Single Responsibility Principle | One class = one responsibility |
| **O** | Open Closed Principle | Open for extension, closed for modification |
| **L** | Liskov Substitution Principle | Child objects must replace parent objects |
| **I** | Interface Segregation Principle | Many small interfaces > one big interface |
| **D** | Dependency Inversion Principle | Depend on abstractions, not concretions |

---

## 📋 ALL 20 INTERVIEW QUESTIONS

### **Q1: What are SOLID Principles?**
**Answer:** Five object-oriented design principles for clean, maintainable, scalable, loosely coupled code.

**Key Points:**
- S = SRP, O = OCP, L = LSP, I = ISP, D = DIP
- Used in large applications (Spring Boot, Microservices)
- Improves readability, flexibility, maintenance

---

### **Q2: What is Single Responsibility Principle (SRP)?**
**Answer:** A class should have only one responsibility and one reason to change.

**Key Points:**
- One class = one job
- Prevents tightly coupled code
- Spring Boot layers follow SRP (Controller, Service, Repository)

---

### **Q3: Real-time example of SRP?**
**Answer:** Spring Boot layered architecture.

**Example:**
```
UserController → Handle HTTP requests
UserService → Business logic
UserRepository → Database operations
EmailService → Email sending
```

---

### **Q4: What is Open Closed Principle (OCP)?**
**Answer:** Software entities should be open for extension but closed for modification.

**Key Points:**
- Add new functionality without changing existing code
- Use interfaces, abstract classes, strategy pattern

---

### **Q5: Real-time example of OCP?**
**Answer:** Payment system with multiple payment methods.

**Example:**
```java
interface PaymentStrategy { void pay(); }
class CardPayment implements PaymentStrategy { }
class UpiPayment implements PaymentStrategy { }
// Add NetBankingPayment without changing existing code
```

---

### **Q6: What is Liskov Substitution Principle (LSP)?**
**Answer:** Child objects must be able to replace parent objects without breaking the application.

**Key Points:**
- Rectangle → Square problem
- Subtypes must honor base class contracts

---

### **Q7: Real-time example of LSP?**
**Answer:** Vehicle hierarchy.

**Example:**
```java
class Vehicle { void start(); }
class Car extends Vehicle { void start(); } // ✅ OK
class Bicycle extends Vehicle { void start(); } // ❌ Problem - no engine
```

---

### **Q8: What is Interface Segregation Principle (ISP)?**
**Answer:** Clients should not be forced to implement interfaces they don't use.

**Key Points:**
- Many small interfaces > one big interface
- Prevents "fat" interfaces

---

### **Q9: Real-time example of ISP?**
**Answer:** Worker interface split into multiple interfaces.

**Example:**
```java
// Bad - one big interface
interface Worker { void work(); void eat(); void sleep(); }

// Good - split interfaces
interface Workable { void work(); }
interface Eatable { void eat(); }
```

---

### **Q10: What is Dependency Inversion Principle (DIP)?**
**Answer:** High-level modules should not depend on low-level modules; both should depend on abstractions.

**Key Points:**
- Depend on interfaces, not implementations
- Foundation of Dependency Injection

---

### **Q11: How Spring Boot follows DIP?**
**Answer:** Through Dependency Injection and interface-based design.

**Example:**
```java
@Service
class OrderService {
    @Autowired
    private PaymentService paymentService; // Interface, not implementation
}
```

---

### **Q12: Tight coupling vs Loose coupling?**
**Answer:** 
- **Tight:** Classes depend directly on each other
- **Loose:** Classes depend on interfaces/abstractions

**Spring Boot:** Uses DI to achieve loose coupling

---

### **Q13: How Dependency Injection helps loose coupling?**
**Answer:** Container injects dependencies instead of objects creating them.

**Benefits:**
- Easy testing (mocking)
- Easy implementation replacement
- Better maintainability

---

### **Q14: How SOLID helps in Microservices?**
**Answer:** 
- **SRP:** Each microservice has one responsibility
- **OCP:** Easy to add new features
- **DIP:** Service boundaries through interfaces
- **ISP:** Clear service contracts

---

### **Q15: Real-time SOLID principles used in your project?**
**Answer:** Spring Boot layered architecture + design patterns.

**Example:**
```
Controller (SRP) → Service Interface (DIP) → Repository (SRP)
Strategy Pattern for payments (OCP)
Small service interfaces (ISP)
```

---

### **Q16: What happens if SOLID principles are not followed?**
**Answer:** 
- Code becomes tightly coupled
- Difficult to maintain and test
- Changes break multiple parts
- Poor scalability
- Hard to debug

---

### **Q17: Interface vs Abstract Class in SOLID?**
**Answer:** 
- **Interface:** Defines contract, supports multiple inheritance, promotes loose coupling
- **Abstract Class:** Shares common implementation, single inheritance

**SOLID prefers interfaces for DIP**

---

### **Q18: How to identify SRP violation in code?**
**Answer:** Look for:
- Classes with multiple responsibilities
- Methods doing unrelated tasks
- Large classes (1000+ lines)
- Multiple teams modifying same class

**Example:** `EmployeeService` doing save, email, report generation

---

### **Q19: How Strategy Pattern supports OCP?**
**Answer:** Allows new algorithms through new implementations without modifying existing code.

**Example:**
```java
interface PaymentStrategy { void pay(); }
// Add new payment method by creating new class
class NetBankingStrategy implements PaymentStrategy { }
```

---

### **Q20: How did you use SOLID principles in Spring Boot project?**
**Answer:** 
- **SRP:** Separate Controller, Service, Repository layers
- **OCP:** Strategy pattern for notifications/payments
- **LSP:** Proper inheritance hierarchies
- **ISP:** Small focused service interfaces
- **DIP:** Interface-based dependency injection

---

## 🚀 INTERVIEW CRAM SHEET

### Most Asked Questions (Must Know)
1. **What are SOLID principles?** - 5 design principles for clean code
2. **Explain SRP with example** - One class = one responsibility
3. **How Spring Boot uses DIP?** - Dependency Injection with interfaces
4. **Strategy Pattern + OCP** - New implementations without modification
5. **Tight vs Loose coupling** - Direct dependency vs interface dependency

### Quick Definitions
- **SRP:** One reason to change
- **OCP:** Open for extension, closed for modification
- **LSP:** Child can replace parent
- **ISP:** Many small interfaces
- **DIP:** Depend on abstractions

### Spring Boot Examples
- **SRP:** Controller → Service → Repository
- **OCP:** Multiple payment strategies
- **DIP:** @Autowired with interfaces
- **ISP:** Small service interfaces
- **LSP:** Proper inheritance in entities

### Code Patterns to Remember
```java
// SRP
class UserService { void createUser(); } // One responsibility

// OCP + Strategy Pattern
interface PaymentStrategy { void pay(); }
class CardPayment implements PaymentStrategy { }

// DIP
@Autowired
private UserService userService; // Interface, not implementation

// ISP
interface Readable { void read(); }
interface Writable { void write(); }
```

---

## 🎯 FINAL TIPS

### Interview Strategy
1. **Start with one-line definition**
2. **Give Spring Boot example**
3. **Explain benefits**
4. **Mention real project usage**

### Common Follow-ups
- "Give real-time example"
- "How does Spring Boot use this?"
- "What happens if not followed?"
- "How to identify violations?"

### Key Phrases to Use
- "loose coupling"
- "maintainable code"
- "scalable applications"
- "interface-based design"
- "dependency injection"

---

**🔥 REMEMBER:** Interviewers want practical understanding, not textbook definitions. Always connect to Spring Boot and real projects!
