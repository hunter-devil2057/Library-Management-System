# Library Management System

A Java-based console application designed to automate and streamline library operations. This system manages book inventory, member registration, book transactions (issue/return), and fine calculation with support for different member types.

---

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Project Structure](#project-structure)
- [Class Descriptions](#class-descriptions)
- [Class Relationships](#class-relationships)
- [Object-Oriented Design](#object-oriented-design)
- [How to Compile and Run](#how-to-compile-and-run)
- [Usage Guide](#usage-guide)
- [Input/Output Examples](#inputoutput-examples)
- [Error Handling](#error-handling)
- [Architecture](#architecture)
- [Fine Structure](#fine-structure)
- [Potential Enhancements](#potential-enhancements)
- [Requirements](#requirements)
- [License](#license)

---

## Overview

The Library Management System is a menu-driven console application that provides essential library management functionality. It demonstrates core Object-Oriented Programming (OOP) concepts including inheritance, polymorphism, encapsulation, and composition.

### Key Capabilities

- Maintain a catalog of books with availability status
- Register library members as Students or Faculty
- Process book issue and return transactions
- Calculate fines based on overdue days and member type
- View comprehensive member status and borrowed books

---

## Features

| Feature | Description |
|---------|-------------|
| **Add Book** | Register new books with unique ID, title, and author |
| **Add Student Member** | Register students with unique ID and name |
| **Add Faculty Member** | Register faculty with unique ID and name |
| **Issue Book** | Issue available books to registered members |
| **Return Book** | Process returns and calculate applicable fines |
| **Display All Books** | List all books with availability status |
| **Display All Members** | List all members with borrowed book count |
| **View Member Status** | Detailed view of member type and borrowed books |
| **Duplicate Prevention** | Prevents duplicate book IDs and member IDs |
| **Automatic Fine Calculation** | Calculates fines based on member type and days late |

---

## Project Structure

```
LibraryManagementSystem/
├── src/
│   ├── Main.java                 # Application entry point and user interface
│   ├── Library.java              # Core library operations and data storage
│   ├── Book.java                 # Book entity with availability tracking
│   ├── Author.java               # Author entity class
│   ├── Member.java               # Abstract base class for library members
│   ├── StudentMember.java        # Student member with student fine rate
│   ├── FacultyMember.java        # Faculty member with faculty fine rate
│   └── TransactionService.java   # Book issue and return transaction handling
├── .gitignore                    # Git ignore configuration
├── LibraryManagementSystem.iml   # IntelliJ IDEA module file
└── README.md                     # This documentation file
```

---

## Class Descriptions

### Main.java
The entry point of the application. Provides a menu-driven interface for user interaction.

| Method | Description |
|--------|-------------|
| `main(String[] args)` | Displays menu, reads user input, and delegates to appropriate services |

**Responsibilities:**
- Display menu options to the user
- Read and validate user input
- Create instances of `Library` and `TransactionService`
- Call appropriate methods based on user choice

---

### Library.java
Core class that manages the library's book inventory and member registry.

| Method | Return Type | Description |
|--------|-------------|-------------|
| `addBook(Book book)` | `boolean` | Adds a book if ID is unique; returns false if duplicate |
| `addMember(Member member)` | `boolean` | Adds a member if ID is unique; returns false if duplicate |
| `findBookById(String bookId)` | `Book` | Searches and returns book by ID; null if not found |
| `findMemberById(String memberId)` | `Member` | Searches and returns member by ID; null if not found |
| `getBooks()` | `List<Book>` | Returns the complete list of books |
| `getMembers()` | `List<Member>` | Returns the complete list of members |

**Data Storage:**
- Uses `ArrayList<Book>` for book inventory
- Uses `ArrayList<Member>` for member registry

---

### Book.java
Represents a book entity with availability tracking.

| Field | Type | Description |
|-------|------|-------------|
| `bookId` | `String` | Unique identifier for the book |
| `title` | `String` | Title of the book |
| `author` | `Author` | Author of the book |
| `isAvailable` | `boolean` | Availability status (true = available) |

| Method | Return Type | Description |
|--------|-------------|-------------|
| `getBookId()` | `String` | Returns the book ID |
| `getTitle()` | `String` | Returns the book title |
| `getAuthor()` | `Author` | Returns the author object |
| `isAvailable()` | `boolean` | Returns availability status |
| `setAvailable(boolean)` | `void` | Sets availability status |
| `toString()` | `String` | Returns formatted book information |

---

### Author.java
Simple entity class representing a book's author.

| Field | Type | Description |
|-------|------|-------------|
| `name` | `String` | Author's name |

| Method | Return Type | Description |
|--------|-------------|-------------|
| `getName()` | `String` | Returns the author name |
| `toString()` | `String` | Returns the author name |

---

### Member.java (Abstract)
Abstract base class for library members. Defines common behavior for all member types.

| Field | Type | Description |
|-------|------|-------------|
| `memberId` | `String` | Unique identifier for the member |
| `name` | `String` | Member's name |
| `borrowedBooks` | `List<Book>` | List of currently borrowed books |

| Method | Return Type | Description |
|--------|-------------|-------------|
| `getMemberId()` | `String` | Returns the member ID |
| `getName()` | `String` | Returns the member name |
| `getBorrowedBooks()` | `List<Book>` | Returns list of borrowed books |
| `borrowBook(Book book)` | `void` | Adds a book to borrowed list |
| `returnBook(Book book)` | `void` | Removes a book from borrowed list |
| `calculateFine(int daysLate)` | `double` | **Abstract** - Implemented by subclasses |
| `toString()` | `String` | Returns formatted member information |

---

### StudentMember.java
Concrete implementation of `Member` for student members.

| Method | Return Type | Description |
|--------|-------------|-------------|
| `calculateFine(int daysLate)` | `double` | Returns `daysLate * 5.0` (Rs. 5 per day) |
| `toString()` | `String` | Returns member info with "(Student)" suffix |

---

### FacultyMember.java
Concrete implementation of `Member` for faculty members.

| Method | Return Type | Description |
|--------|-------------|-------------|
| `calculateFine(int daysLate)` | `double` | Returns `daysLate * 2.0` (Rs. 2 per day) |
| `toString()` | `String` | Returns member info with "(Faculty)" suffix |

---

### TransactionService.java
Handles all book transaction operations (issue and return).

| Method | Return Type | Description |
|--------|-------------|-------------|
| `issueBook(String bookId, String memberId)` | `void` | Issues an available book to a member |
| `returnBook(String bookId, String memberId, int daysLate)` | `void` | Processes book return and calculates fine |

**Transaction Validation:**
- Checks if book exists
- Checks if member exists
- Verifies book availability before issue
- Verifies book is actually borrowed before return

---

## Class Relationships

```
┌─────────────────────────────────────────────────────────────────┐
│                        Main.java                                │
│                    (Entry Point)                                │
└──────────────────────┬──────────────────────────────────────────┘
                       │ uses
                       ▼
┌──────────────────────────────┐      ┌──────────────────────────┐
│        Library.java          │◄─────│   TransactionService.java │
│  - books: List<Book>        │      │   - library: Library      │
│  - members: List<Member>    │      │   + issueBook()           │
│  + addBook()                │      │   + returnBook()          │
│  + addMember()              │      └──────────────────────────┘
│  + findBookById()           │
│  + findMemberById()         │
└──────────────────────────────┘
         │ contains
         ├──────────────────────────────┐
         ▼                              ▼
┌──────────────────┐         ┌───────────────────────┐
│    Book.java     │         │     Member.java       │
│  - bookId        │         │     (Abstract)        │
│  - title         │         │  - memberId           │
│  - author ───────┼───┐     │  - name               │
│  - isAvailable   │   │     │  - borrowedBooks ─────┼─────┐
└──────────────────┘   │     │  + calculateFine()    │     │
                       ▼     └───────────┬───────────┘     │
               ┌─────────────┐           │                 │
               │ Author.java │           ├─────────────────┤
               │  - name     │           │                 │
               └─────────────┘           ▼                 ▼
                            ┌─────────────────┐  ┌─────────────────┐
                            │ StudentMember   │  │ FacultyMember   │
                            │ calculateFine() │  │ calculateFine() │
                            │ = days * 5.0    │  │ = days * 2.0    │
                            └─────────────────┘  └─────────────────┘
```

---

## Object-Oriented Design

### Inheritance
- `Member` is the abstract base class
- `StudentMember` and `FacultyMember` inherit from `Member`
- Both subclasses implement the abstract method `calculateFine()`

### Polymorphism
- `calculateFine()` behaves differently based on member type
  - Student: Rs. 5 per day late
  - Faculty: Rs. 2 per day late
- `toString()` is overridden in each subclass to include member type

### Encapsulation
- All class fields are `private`
- Access through public getter/setter methods
- Internal state is protected from direct external modification

### Composition
- `Library` contains `List<Book>` and `List<Member>`
- `TransactionService` has-a `Library` (dependency injection)
- `Book` has-an `Author`

---

## How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line terminal

### Compilation
```bash
# Navigate to the project root directory
cd LibraryManagementSystem

# Compile all Java source files
javac src/*.java
```

### Running the Application
```bash
# Run the application
java -cp src Main
```

### Using IntelliJ IDEA
1. Open the project folder in IntelliJ IDEA
2. The IDE will automatically detect the `.iml` configuration
3. Right-click on `Main.java` and select "Run Main.main()"

---

## Usage Guide

Upon starting the application, you will see the following menu:

```
=== LIBRARY MANAGEMENT SYSTEM ===
1. Add Book
2. Add Student Member
3. Add Faculty Member
4. Issue Book
5. Return Book
6. Display All Books
7. Display All Members (Basic)
8. View Member Status (Detailed)
9. Exit
Enter choice: _
```

### Menu Options Explained

| Option | Action | Required Input |
|--------|--------|----------------|
| 1 | Add Book | Book ID, Title, Author Name |
| 2 | Add Student Member | Student ID, Student Name |
| 3 | Add Faculty Member | Faculty ID, Faculty Name |
| 4 | Issue Book | Book ID, Member ID |
| 5 | Return Book | Book ID, Member ID, Days Late |
| 6 | Display Books | None |
| 7 | Display Members | None |
| 8 | View Member Status | Member ID |
| 9 | Exit | None |

---

## Input/Output Examples

### Example 1: Adding a Book
```
=== LIBRARY MANAGEMENT SYSTEM ===
Enter choice: 1
Book ID: B001
Title: Data Structures and Algorithms
Author Name: Thomas Cormen
Book added successfully!
```

### Example 2: Adding a Member
```
Enter choice: 2
Student ID: S001
Student Name: John Smith
Member added successfully!
```

### Example 3: Issuing a Book
```
Enter choice: 4
Book ID: B001
Member ID: S001
Book issued successfully to John Smith
```

### Example 4: Returning a Book with Fine
```
Enter choice: 5
Book ID: B001
Member ID: S001
Days late: 3
Book returned successfully!
Fine for 3 days late: Rs. 15.0
```

### Example 5: Viewing Member Status
```
Enter choice: 8
Enter Member ID: S001

=== MEMBER STATUS ===
Member[S001]: John Smith | Borrowed Books: 1
Type: Student
Borrowed Books:
   -> Data Structures and Algorithms (B001)
```

---

## Error Handling

The system handles the following error scenarios:

| Scenario | Error Message |
|----------|---------------|
| Duplicate Book ID | "Sorry, Book with this ID already exists!" |
| Duplicate Member ID | "Sorry, Member with this ID already exists!" |
| Book not found (Issue) | "Book with ID 'X' does not exist!" |
| Member not found (Issue) | "Member with ID 'X' does not exist!" |
| Book already issued | "Book is already issued to someone else!" |
| Book not borrowed (Return) | "This book was not issued!" |
| Member not found (View) | "Sorry, Member not found!" |
| Invalid menu choice | "Invalid choice!" |

---

## Architecture

```
┌──────────────────────────────────────────────────────────────┐
│                     PRESENTATION LAYER                        │
│                         Main.java                            │
│              (User Interface / Menu System)                   │
└─────────────────────────────┬────────────────────────────────┘
                              │
                              ▼
┌──────────────────────────────────────────────────────────────┐
│                     SERVICE LAYER                             │
│                   TransactionService                          │
│              (Business Logic for Transactions)                │
└─────────────────────────────┬────────────────────────────────┘
                              │
                              ▼
┌──────────────────────────────────────────────────────────────┐
│                      DATA LAYER                               │
│                       Library                                │
│          (Data Storage and Retrieval Operations)             │
└─────────────────────────────┬────────────────────────────────┘
                              │
                              ▼
┌──────────────────────────────────────────────────────────────┐
│                     ENTITY LAYER                              │
│    Book, Author, Member, StudentMember, FacultyMember        │
│              (Data Models / Domain Objects)                   │
└──────────────────────────────────────────────────────────────┘
```

---

## Fine Structure

| Member Type | Fine Rate | Example (5 days late) |
|-------------|-----------|----------------------|
| Student | Rs. 5.00 per day | Rs. 25.00 |
| Faculty | Rs. 2.00 per day | Rs. 10.00 |

**Formula:**
```
Fine = Days Late × Fine Rate per Day
```

---

## Potential Enhancements

### Data Persistence
- Add database connectivity (MySQL, SQLite)
- Implement file-based storage for data persistence
- Add serialization support

### Extended Features
- Book search by title or author
- Member search by name
- Book reservation system
- Due date tracking (instead of manual days late input)
- Book categories/genres
- Multiple copies of the same book
- Book deletion and member removal
- Transaction history log

### User Interface Improvements
- Graphical User Interface (GUI) using JavaFX or Swing
- Web-based interface using Spring Boot
- Color-coded terminal output

### Additional Business Logic
- Maximum books limit per member type
- Book borrowing duration limits (e.g., 14 days for students, 30 days for faculty)
- Member suspension for unpaid fines
- Overdue notifications
- Book availability queue (waitlist)

---

## Requirements

| Requirement | Version |
|-------------|---------|
| Java Development Kit (JDK) | 8.0 or higher |
| Operating System | Windows, macOS, or Linux |
| IDE (Optional) | IntelliJ IDEA, Eclipse, or VS Code |

---

## Author

**Manish**

---

## License

This project is for educational purposes.
