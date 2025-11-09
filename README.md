# Employee-Payroll-System-Java-Oops-Project

# ☕ Employee Payroll System in Java

This repository contains a simple Java application that demonstrates the use of **Object-Oriented Programming (OOP)** principles like **Abstraction**, **Inheritance**, and **Polymorphism** to manage a basic employee payroll system.

-----

## ✨ Features

  * **Employee Abstraction:** Uses an `abstract class` (`Employee`) to define common attributes (name, ID) and behavior (calculating salary) for all employees.
  * **Polymorphism:** Subclasses (`fulltimeEmployee` and `PartTimeEmployee`) implement the abstract `calculatesalary()` method differently, showcasing runtime polymorphism.
  * **Payroll Management:** The `payrollsystem` class uses an `ArrayList` to manage a collection of `Employee` objects, allowing for adding, removing, and displaying employee details.
  * **Interactive Input:** The `main` class uses `Scanner` to allow users to interactively input details for new employees.

-----

## 🏗️ Project Structure

The code is contained within a single set of classes, demonstrating the core OOP concepts:

  * `Employee` (Abstract Class): Base class for all employees.
  * `fulltimeEmployee` (Concrete Class): Extends `Employee`, calculates salary based on a monthly salary.
  * `PartTimeEmployee` (Concrete Class): Extends `Employee`, calculates salary based on hours worked and an hourly rate.
  * `payrollsystem` (Manager Class): Handles the collection and management of employees.
  * `main` (Main Class): Contains the execution logic and user interaction.

-----

## 🚀 How to Run

1.  **Save the Code:** Save the provided Java code into a single file named `main.java`.
2.  **Compile:** Open your terminal or command prompt, navigate to the directory where you saved the file, and compile the code:
    ```bash
    javac main.java
    ```
3.  **Run:** Execute the compiled class file:
    ```bash
    java main
    ```
4.  **Follow Prompts:** The application will prompt you to enter the number of employees and their respective details (type, ID, name, salary/hours/rate).

-----

## 🎯 Key OOP Concepts Demonstrated

| Concept | Description | Example in Code |
| :--- | :--- | :--- |
| **Abstraction** | Hiding implementation details and showing only essential information. | The `Employee` abstract class with the abstract `calculatesalary()` method. |
| **Inheritance** | Creating new classes (subclasses) from existing classes (superclasses). | `fulltimeEmployee` and `PartTimeEmployee` extend `Employee`. |
| **Polymorphism** | The ability of an object to take on many forms; methods performing different tasks based on the object. | The `calculatesalary()` method behaves differently in `fulltimeEmployee` and `PartTimeEmployee`. |
| **Encapsulation** | Bundling data (fields) and the methods that operate on the data. | `private` fields in all classes (`name`, `id`, `monthlysalary`, etc.) accessed via public methods (`getName()`, `getid()`). |

-----

