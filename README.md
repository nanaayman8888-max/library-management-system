# Library Management System (Java Swing OOP)
Desktop GUI application built with Java Swing to manage library items and demonstrate core Object-Oriented Programming concepts.
## Project Structure
 * src/oop/java/project/LibraryItem.java — Abstract base class (Abstraction & Encapsulation)
 * src/oop/java/project/Book.java — Subclass ($0.50/day late fee)
 * src/oop/java/project/Magazine.java — Subclass ($0.25/day late fee, capped at $5.00)
 * src/oop/java/project/LibraryGUI.java — Swing GUI & ArrayList<LibraryItem> (Polymorphism)
## Features & GUI Controls
 * Add Book: Adds a Book item with title and author.
 * Add Magazine: Adds a Magazine item with title and issue number.
 * Borrow: Marks a selected available item as borrowed.
 * Return: Marks a borrowed item as returned and displays the late fee.
 * Calculate Late Fee: Previews the late fee for a given number of overdue days.
## How to Run
 1. Open the project in Apache NetBeans (or compile with javac from src).
 2. Run LibraryGUI.main (oop.java.project.LibraryGUI).
