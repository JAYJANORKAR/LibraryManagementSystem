# Library Management System (Java, OOP)

A Library Management System built using Object-Oriented Programming (OOP) concepts in Java.
This console-based project allows users to manage books and users, issue and return books, and view the available collection.

---

## Features:

- Add new books and users
- Issue books to registered users
- Return issued books
- Display all books with their status (Issued / Available)
- Implemented using OOP principles: Encapsulation, Abstraction, and Class Interactions

---

## Object-Oriented Design:

Classes Used:
1. Book – Represents a book with attributes like id, title, author, and isIssued.
2. User – Represents a library user with a unique userId and name.
3. Library – Handles the core logic such as adding books/users, issuing, returning, and listing books.
4. Main – Contains the main method and CLI menu for user interaction.

---

## How to Run:

1. Compile the Java files:
   javac librarymanagement/*.java

2. Run the program:
   java librarymanagement.Main

---

## Sample Output:

Book added: Java Programming
Book added: Python Basics
User added: Alice
User added: Bob

--- Library Menu ---
1. Show All Books
2. Issue Book
3. Return Book
4. Exit
Enter your choice: 1

List of Books:
1 - Java Programming by James Gosling (Available)
2 - Python Basics by Guido van Rossum (Available)

---

## Concepts Used:

- Classes and Objects
- Encapsulation (private fields with public getters/setters)
- Constructor Overloading
- Method Overloading and Overriding
- Collection Framework (ArrayList)

## Requirements:

- Java JDK 8 or above
- Any IDE (Eclipse, IntelliJ IDEA, VS Code) or terminal

---

## Future Enhancements:

- Add book search feature
- Save data to a database (MySQL)
- Add login system for users/admin
- Implement file storage for book records

