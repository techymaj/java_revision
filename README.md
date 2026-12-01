# JAVA PROGRAMMING REVISION WORKBOOK
## From Fundamentals to Object-Oriented Programming

**Purpose:** Guided practical revision through progressively challenging Java programming exercises.

**Instructions:**
- Attempt every exercise before consulting notes or external resources.
- Write, compile and execute your programs.
- Discuss the guiding questions with your partner.
- Be prepared to explain why your implementation works.
- Do not simply reproduce code. Understand it.

---

# PART 1: JAVA FUNDAMENTALS

## Exercise 01 — Student Information

**Concepts:** Variables, data types, declaration, initialization and output.

Write a Java program that stores and displays the following information about a student:

- Full name
- Age
- Registration number
- Course
- Current CGPA

### Guiding Questions

1. What is a variable?
2. What is the difference between declaring and initializing a variable?
3. Which data types would you use for each piece of information?
4. What is the difference between primitive and non-primitive data types?
5. Can a variable declared as `final` be reassigned?

---

## Exercise 02 — The Calculator

**Concepts:** Arithmetic operators, expressions, operator precedence and type casting.

Write a Java program that accepts two numbers and performs the following operations:

- Addition
- Subtraction
- Multiplication
- Division
- Modulus

Display the results of each operation.

### Guiding Questions

1. What are arithmetic operators?
2. What happens when you divide two integers?
3. What is type casting?
4. What is operator precedence?
5. What happens when the second number is zero?
6. What is the difference between implicit and explicit type casting?

---

## Exercise 03 — Student Grading System

**Concepts:** Conditional statements, relational operators and logical operators.

Write a program that accepts a student's mark and determines their grade using the following grading scale:

| Marks | Grade |
|---|---|
| 80–100 | A |
| 70–79 | B |
| 60–69 | C |
| 50–59 | D |
| 0–49 | F |

Your program should also reject invalid marks.

### Guiding Questions

1. What are conditional statements?
2. What is the difference between `if`, `else if` and `else`?
3. What are relational operators?
4. What are logical operators?
5. What is the difference between `&&` and `||`?
6. When would you use `switch` instead of `if-else`?
7. How would you prevent someone from entering a mark greater than 100 or less than zero?

---

# PART 2: REPETITION AND DATA STRUCTURES

## Exercise 04 — Multiplication Table

**Concepts:** Iteration and loops.

Write a program that accepts an integer and generates its multiplication table from 1 to 12.

### Guiding Questions

1. What is iteration?
2. What is the difference between `for`, `while` and `do-while`?
3. What is an infinite loop?
4. What do `break` and `continue` do?
5. Which loop would you choose for this problem, and why?

---

## Exercise 05 — Student Marks Manager

**Concepts:** Arrays, indexing, traversal and array manipulation.

Write a program that stores the marks of five students in an array.

Your program should calculate and display:

- All five marks.
- The total marks.
- The average mark.
- The highest mark.
- The lowest mark.

### Guiding Questions

1. What is an array?
2. How do you declare and initialize an array?
3. Why does array indexing begin at zero?
4. What happens when you access an invalid array index?
5. How do you traverse an array?
6. What is the difference between `array.length` and `String.length()`?
7. Can an array store different data types?

---

## Exercise 06 — Reusable Calculator

**Concepts:** Methods, parameters, arguments, return types and method overloading.

Refactor Exercise 02 so that each arithmetic operation is implemented in its own method.

Your calculator should have separate methods for:

- Addition
- Subtraction
- Multiplication
- Division
- Modulus

### Guiding Questions

1. What is a method?
2. What is the difference between a parameter and an argument?
3. What is a return type?
4. What is the difference between `void` and `int` as return types?
5. What is method overloading?
6. What is the difference between static and instance methods?
7. Can two methods have the same name but different parameter lists?

---

# PART 3: CLASSES AND OBJECTS

## Exercise 07 — Student Registration

**Concepts:** Classes, objects, attributes, constructors and object instantiation.

Create a class called `Student` with the following attributes:

- Name
- Registration number
- Age
- Course

Create at least three student objects and display their information.

### Guiding Questions

1. What is a class?
2. What is an object?
3. What is the difference between a class and an object?
4. What is object instantiation?
5. What is a constructor?
6. What happens when you declare a parameterized constructor?
7. What is the difference between a default constructor and a no-argument constructor?
8. What does the `this` keyword represent?
9. Can a constructor have a return type?

---

# PART 4: THE FOUR PILLARS OF OOP

## Exercise 08 — Bank Account

**Concepts:** Encapsulation and access modifiers.

Create a `BankAccount` class with the following attributes:

- Account number
- Account holder
- Account balance

Implement methods for:

- Depositing money.
- Withdrawing money.
- Checking the account balance.

The balance must not be directly accessible or modifiable from outside the class.

### Guiding Questions

1. What is encapsulation?
2. What are access modifiers?
3. What is the difference between `private`, `public` and `protected`?
4. Why should attributes sometimes be private?
5. What are getters and setters?
6. Is encapsulation simply making all variables private?
7. How does encapsulation help protect an object's state?

---

## Exercise 09 — Person and Student

**Concepts:** Inheritance, superclass, subclass, `extends` and `super`.

Create a `Person` class with:

- Name
- Age

Create a `Student` class that inherits from `Person` and introduces:

- Registration number
- Course

Create student objects and display their information.

### Guiding Questions

1. What is inheritance?
2. What is the purpose of `extends`?
3. What is the difference between a parent and child class?
4. Can Java classes have multiple direct superclasses?
5. What is the purpose of `super`?
6. What is constructor chaining?
7. Can a subclass access private members of its superclass directly?
8. What is the difference between inheritance and composition?

---

## Exercise 10 — Abstract Payment System

**Concepts:** Abstraction, abstract classes and abstract methods.

Create an abstract class called `Payment` with an abstract method called `processPayment()`.

Create three subclasses:

- `MobileMoneyPayment`
- `CardPayment`
- `BankTransferPayment`

Each subclass must implement its own version of `processPayment()`.

### Guiding Questions

1. What is abstraction?
2. What is an abstract class?
3. What is an abstract method?
4. Can an abstract class have constructors and concrete methods?
5. Can you instantiate an abstract class?
6. What is an interface?
7. How does an interface differ from an abstract class?
8. Can a class implement multiple interfaces?
9. Can an abstract class implement an interface without implementing all its methods?

---

## Exercise 11 — Polymorphic Payments

**Concepts:** Polymorphism, method overriding, upcasting and dynamic method dispatch.

Using Exercise 10, create a program that processes different payment types through a common `Payment` reference.

For example:

```java
Payment payment = new MobileMoneyPayment();
payment.processPayment();
```

Repeat the process with the other payment types.

### Guiding Questions

1. What does polymorphism mean?
2. What is compile-time polymorphism?
3. What is runtime polymorphism?
4. How does method overloading differ from method overriding?
5. What is dynamic method dispatch?
6. What is upcasting?
7. Can a superclass reference point to a subclass object?
8. Which method implementation executes when an overridden method is called?
9. What determines which members can be accessed through a reference?

---

## Exercise 12 — Method Overloading vs Method Overriding

**Concepts:** Compile-time and runtime polymorphism.

Create a class with overloaded methods called `calculateArea()` that calculate the area of:

- A square.
- A rectangle.
- A circle.

Then create a parent class with a method called `displayDetails()` and override it in two subclasses.

### Guiding Questions

1. How does Java determine which overloaded method to execute?
2. At what stage is overloading resolved?
3. At what stage is overriding resolved?
4. Can static methods be overridden in the same way as instance methods?
5. Can a final method be overridden?
6. Can a final class be extended?
7. Can you overload a method by changing only its return type?
8. What is the role of the `@Override` annotation?

---

# PART 5: EXCEPTION HANDLING

## Exercise 13 — Safe Calculator

**Concepts:** Exceptions, exception handling, try, catch and finally.

Modify your calculator to handle invalid inputs and arithmetic errors.

Your program should:

- Handle division by zero.
- Handle invalid user input.
- Display meaningful error messages.
- Continue running after recoverable errors.

### Guiding Questions

1. What is an exception?
2. What is the difference between an error and an exception?
3. What is the purpose of `try` and `catch`?
4. What is the purpose of `finally`?
5. What is the difference between checked and unchecked exceptions?
6. What is the relationship between `Exception` and `RuntimeException`?
7. What is the difference between `throw` and `throws`?
8. What happens when an exception is not handled?
9. Can one `try` block have multiple `catch` blocks?
10. What is exception propagation?

---

## Exercise 14 — Custom Exception

**Concepts:** Custom exceptions, exception inheritance and throwing exceptions.

Create a custom exception called `InsufficientFundsException`.

Modify your Bank Account program so that withdrawing more money than the available balance throws this exception.

### Guiding Questions

1. What is a custom exception?
2. How do you create one?
3. Why would you extend `Exception` rather than `RuntimeException`, or vice versa?
4. What happens when you throw an exception?
5. Why might you want to propagate an exception instead of handling it immediately?
6. What is the difference between throwing and catching an exception?

---

# PART 6: FINAL INTEGRATED CHALLENGE

## Exercise 15 — Student Management System

**Concepts:** Complete Java integration.

Build a console-based Student Management System.

The program should allow users to:

1. Register a student.
2. View registered students.
3. Record student marks.
4. Calculate student averages.
5. Display student grades.
6. Search for a student using their registration number.
7. Handle invalid operations and inputs.

### Technical Requirements

Your implementation must demonstrate the following:

| Requirement | Concept |
|---|---|
| Variables and data types | Fundamentals |
| Arithmetic operators | Calculations |
| Conditional statements | Decision making |
| Loops | Repetition |
| Arrays | Data storage |
| Methods | Code reuse |
| Classes and objects | OOP foundations |
| Constructors | Object initialization |
| Encapsulation | Data protection |
| Inheritance | Class relationships |
| Abstraction | Abstract classes |
| Polymorphism | Method overriding and dynamic dispatch |
| Exception handling | Error management |

### Additional Challenges

1. Prevent duplicate student registration numbers.
2. Prevent invalid marks.
3. Allow students to have different courses.
4. Introduce different student categories using inheritance.
5. Use polymorphism to display different student details.
6. Implement custom exceptions for invalid operations.
7. Ensure the program continues running until the user chooses to exit.

---

# FINAL DISCUSSION

After completing the exercises, discuss the following:

1. What is the difference between procedural programming and object-oriented programming?
2. What are the four pillars of OOP?
3. What is the difference between a class and an interface?
4. What is the difference between method overloading and method overriding?
5. What is the difference between compile-time and runtime polymorphism?
6. What is the difference between checked and unchecked exceptions?
7. What is the difference between `final`, `finally` and `finalize()`?
8. What is the difference between `this` and `super`?
9. What is the difference between static and instance members?
10. What happens during Java program compilation and execution?

---

**END OF WORKBOOK**

*Remember: Don't just make it work. Understand why it works.*