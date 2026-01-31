# Library Management System - Complete Documentation

## 📋 Table of Contents
1. [Project Overview](#project-overview)
2. [Objectives](#objectives)
3. [System Architecture](#system-architecture)
4. [Class Diagrams](#class-diagrams)
5. [UML Diagrams](#uml-diagrams)
6. [Setup and Installation](#setup-and-installation)
7. [Code Structure](#code-structure)
8. [Technical Requirements Compliance](#technical-requirements-compliance)
9. [Features Implemented](#features-implemented)
10. [Screenshots](#screenshots)
11. [Challenges Faced](#challenges-faced)
12. [Future Enhancements](#future-enhancements)

---

## 🎯 Project Overview

The **Library Management System** is a Java-based console application that demonstrates Object-Oriented Programming (OOP) principles. The system allows librarians to manage books, register members, process book borrowing and returns, and search for books efficiently.

### Key Highlights:
- **Language**: Java 8+
- **Paradigm**: Object-Oriented Programming
- **Architecture**: Model-Management-UI (3-tier architecture)
- **Data Structure**: ArrayList for dynamic data storage
- **Design Principles**: Encapsulation, Abstraction, Single Responsibility

---

## 🎯 Objectives

### Primary Objectives:
1. ✅ Implement proper OOP principles (Encapsulation, Abstraction)
2. ✅ Create reusable and maintainable classes
3. ✅ Manage library operations efficiently
4. ✅ Provide user-friendly console interface
5. ✅ Demonstrate understanding of class relationships

### Learning Outcomes:
- Understanding of classes and objects
- Implementation of encapsulation using private fields
- Creation of getters and setters
- Working with ArrayLists and collections
- Building multi-class applications
- Menu-driven program design

---

## 🏗️ System Architecture

### Three-Tier Architecture:

```
┌─────────────────────────────────────────────┐
│           Presentation Layer (UI)            │
│         LibrarySystem.java                   │
│   - Menu-driven interface                    │
│   - User input handling                      │
│   - Display formatting                       │
└─────────────────┬───────────────────────────┘
                  │
┌─────────────────▼───────────────────────────┐
│        Business Logic Layer                  │
│         Library.java                         │
│   - Book management operations               │
│   - Member management operations             │
│   - Search functionality                     │
│   - Validation logic                         │
└─────────────────┬───────────────────────────┘
                  │
┌─────────────────▼───────────────────────────┐
│           Data Model Layer                   │
│      Book.java & Member.java                 │
│   - Data structures                          │
│   - Business entities                        │
│   - Data encapsulation                       │
└─────────────────────────────────────────────┘
```

### Package Structure:
```
library/
├── models/          (Data Model Layer)
│   ├── Book.java
│   └── Member.java
├── management/      (Business Logic Layer)
│   └── Library.java
└── ui/             (Presentation Layer)
    └── LibrarySystem.java
```

---

## 📊 Class Diagrams

### Complete Class Diagram:

```
┌─────────────────────────────────────┐
│            Book                      │
├─────────────────────────────────────┤
│ - isbn: String                       │
│ - title: String                      │
│ - author: String                     │
│ - genre: String                      │
│ - isAvailable: boolean               │
├─────────────────────────────────────┤
│ + Book(isbn, title, author, genre)  │
│ + getIsbn(): String                  │
│ + getTitle(): String                 │
│ + getAuthor(): String                │
│ + getGenre(): String                 │
│ + isAvailable(): boolean             │
│ + setIsbn(isbn: String): void        │
│ + setTitle(title: String): void      │
│ + setAuthor(author: String): void    │
│ + setGenre(genre: String): void      │
│ + setAvailable(available: boolean)   │
│ + displayInfo(): void                │
└─────────────────────────────────────┘
                 △
                 │
                 │ uses
                 │
┌─────────────────▼───────────────────┐
│            Member                    │
├─────────────────────────────────────┤
│ - memberId: String                   │
│ - name: String                       │
│ - contact: String                    │
│ - borrowedBooks: ArrayList<Book>     │
├─────────────────────────────────────┤
│ + Member(memberId, name, contact)    │
│ + getMemberId(): String              │
│ + getName(): String                  │
│ + getContact(): String               │
│ + getBorrowedBooks(): ArrayList      │
│ + setMemberId(memberId: String)      │
│ + setName(name: String)              │
│ + setContact(contact: String)        │
│ + borrowBook(book: Book): boolean    │
│ + returnBook(book: Book): boolean    │
│ + displayInfo(): void                │
└─────────────────────────────────────┘
                 △
                 │
                 │ manages
                 │
┌─────────────────▼───────────────────┐
│            Library                   │
├─────────────────────────────────────┤
│ - books: ArrayList<Book>             │
│ - members: ArrayList<Member>         │
├─────────────────────────────────────┤
│ + Library()                          │
│ + addBook(book: Book): void          │
│ + addMember(member: Member): void    │
│ + findBookByIsbn(isbn: String): Book│
│ + findMemberById(id: String): Member│
│ + searchBooks(keyword: String): List│
│ + displayAllBooks(): void            │
│ + displayAvailableBooks(): void      │
│ + displayAllMembers(): void          │
└─────────────────────────────────────┘
                 △
                 │
                 │ uses
                 │
┌─────────────────▼───────────────────┐
│        LibrarySystem                 │
├─────────────────────────────────────┤
│ - library: Library                   │
│ - scanner: Scanner                   │
├─────────────────────────────────────┤
│ + main(args: String[]): void         │
│ - displayMenu(): void                │
│ - addNewBook(): void                 │
│ - registerNewMember(): void          │
│ - searchBooks(): void                │
│ - borrowBook(): void                 │
│ - returnBook(): void                 │
│ - loadSampleData(): void             │
│ - getIntInput(prompt: String): int   │
└─────────────────────────────────────┘
```

### Relationships:
- **Library** has a **composition** relationship with **Book** and **Member**
- **Member** has an **association** relationship with **Book** (through borrowedBooks)
- **LibrarySystem** depends on **Library**, **Book**, and **Member**

---

## 🔄 UML Diagrams

### 1. Use Case Diagram:

```
                    Library Management System
┌─────────────────────────────────────────────────────┐
│                                                       │
│    ┌──────────┐                                      │
│    │Librarian │                                      │
│    └────┬─────┘                                      │
│         │                                            │
│         ├─────── (Add Book)                          │
│         │                                            │
│         ├─────── (Register Member)                   │
│         │                                            │
│         ├─────── (Search Books)                      │
│         │                                            │
│         ├─────── (Display Books)                     │
│         │                                            │
│         ├─────── (Process Borrowing)                 │
│         │                                            │
│         └─────── (Process Return)                    │
│                                                       │
└─────────────────────────────────────────────────────┘
```

### 2. Sequence Diagram - Borrowing a Book:

```
Librarian    LibrarySystem    Library       Member        Book
    │              │              │            │            │
    │─── Enter ───>│              │            │            │
    │   Member ID  │              │            │            │
    │              │              │            │            │
    │              │─ findMember─>│            │            │
    │              │              │            │            │
    │              │<─── member ──│            │            │
    │              │              │            │            │
    │─── Enter ───>│              │            │            │
    │   Book ISBN  │              │            │            │
    │              │              │            │            │
    │              │─── findBook ─>            │            │
    │              │              │            │            │
    │              │<──── book ───│            │            │
    │              │              │            │            │
    │              │───────── borrowBook ─────>│            │
    │              │              │            │            │
    │              │              │            │─ check ───>│
    │              │              │            │ available  │
    │              │              │            │            │
    │              │              │            │<───────────│
    │              │              │            │   true     │
    │              │              │            │            │
    │              │              │            │─ setAvail ─>
    │              │              │            │   false    │
    │              │              │            │            │
    │              │              │<─ return ──│            │
    │              │              │   true     │            │
    │              │              │            │            │
    │<─ Display ───│              │            │            │
    │  "Success"   │              │            │            │
```

### 3. Activity Diagram - Main Menu Flow:

```
        ┌─────────┐
        │  Start  │
        └────┬────┘
             │
        ┌────▼────────┐
        │Display Menu │
        └────┬────────┘
             │
        ┌────▼─────────┐
        │Get User Input│
        └────┬─────────┘
             │
     ┌───────▼───────┐
     │ Switch Choice │
     └┬──┬──┬──┬──┬──┘
      │  │  │  │  │
   ┌──▼┐ │  │  │ ┌▼──────┐
   │Add│ │  │  │ │ Exit  │
   │Book │  │  │ └┬──────┘
   └──┬┘ │  │  │  │
      │  │  │  │  ▼
      │ ┌▼──▼──▼──┐ End
      │ │ Other   │
      │ │Operations│
      │ └────┬────┘
      │      │
      └──────┴──────┐
                    │
             ┌──────▼──────┐
             │ Loop Back   │
             │ to Menu     │
             └─────────────┘
```

---

## 🛠️ Setup and Installation

### Prerequisites:
- Java Development Kit (JDK) 8 or higher
- IntelliJ IDEA (or any Java IDE)
- Git (for version control)

### Installation Steps:

#### Step 1: Clone the Repository
```bash
git clone https://github.com/yourusername/LibraryManagementSystem.git
cd LibraryManagementSystem
```

#### Step 2: Open in IntelliJ IDEA
1. Launch IntelliJ IDEA
2. Click **File → Open**
3. Navigate to the cloned project folder
4. Click **OK**

#### Step 3: Configure JDK
1. Go to **File → Project Structure**
2. Under **Project Settings → Project**
3. Set **Project SDK** to Java 8 or higher
4. Click **Apply** and **OK**

#### Step 4: Build the Project
1. Go to **Build → Build Project**
2. Wait for the build to complete

#### Step 5: Run the Application
1. Navigate to `src/library/ui/LibrarySystem.java`
2. Right-click on the file
3. Select **Run 'LibrarySystem.main()'**

### Alternative: Command Line Execution
```bash
# Navigate to src directory
cd src

# Compile all Java files
javac library/models/*.java library/management/*.java library/ui/*.java

# Run the application
java library.ui.LibrarySystem
```

---

## 📁 Code Structure

### Project Directory Structure:
```
LibraryManagementSystem/
├── src/
│   └── library/
│       ├── models/
│       │   ├── Book.java           # Book entity class
│       │   └── Member.java         # Member entity class
│       ├── management/
│       │   └── Library.java        # Library operations class
│       └── ui/
│           └── LibrarySystem.java  # Main application with UI
├── docs/
│   ├── ClassDiagram.png            # Class diagram image
│   ├── UseCaseDiagram.png          # Use case diagram
│   └── SequenceDiagram.png         # Sequence diagram
├── .gitignore                       # Git ignore file
└── README.md                        # Project README
```

### Code Organization Explanation:

#### 1. **models Package** (Data Layer)
- **Purpose**: Contains entity classes representing real-world objects
- **Book.java**: Represents a book with properties and behaviors
- **Member.java**: Represents a library member with borrowing capabilities

#### 2. **management Package** (Business Logic Layer)
- **Purpose**: Contains classes that manage business operations
- **Library.java**: Central class managing all library operations including:
    - Book inventory management
    - Member registration
    - Search functionality
    - Validation logic

#### 3. **ui Package** (Presentation Layer)
- **Purpose**: Handles user interaction and display
- **LibrarySystem.java**: Main entry point with:
    - Menu-driven interface
    - Input validation
    - User interaction flow

### Design Patterns Used:
1. **Single Responsibility Principle**: Each class has one clear purpose
2. **Encapsulation**: Private fields with public getters/setters
3. **Separation of Concerns**: UI, business logic, and data are separated

---

## ✅ Technical Requirements Compliance

### Requirement 1: Book Class with Required Attributes ✅
**Implementation:**
```java
class Book {
    private String isbn;        // ✅ ISBN
    private String title;       // ✅ Title
    private String author;      // ✅ Author
    private String genre;       // ✅ Genre
    private boolean isAvailable; // ✅ Availability
}
```
**Status**: COMPLETED

### Requirement 2: Member Class with Required Attributes ✅
**Implementation:**
```java
class Member {
    private String memberId;                    // ✅ Member ID
    private String name;                        // ✅ Name
    private String contact;                     // ✅ Contact
    private ArrayList<Book> borrowedBooks;      // ✅ Borrowed Books
}
```
**Status**: COMPLETED

### Requirement 3: Proper Encapsulation ✅
**Implementation:**
- All fields are `private`
- Public getters for reading values
- Public setters for modifying values
- Validation can be added in setters

**Example:**
```java
private String isbn;
public String getIsbn() { return isbn; }
public void setIsbn(String isbn) { this.isbn = isbn; }
```
**Status**: COMPLETED

### Requirement 4: Borrow and Return Functionality ✅
**Implementation in Member.java:**
```java
public boolean borrowBook(Book book) {
    if(book.isAvailable()) {
        borrowedBooks.add(book);
        book.setAvailable(false);
        return true;
    }
    return false;
}

public boolean returnBook(Book book) {
    if(borrowedBooks.contains(book)) {
        borrowedBooks.remove(book);
        book.setAvailable(true);
        return true;
    }
    return false;
}
```
**Status**: COMPLETED

### Requirement 5: Library Class to Manage Operations ✅
**Implementation:**
- Manages collections of books and members
- Provides add, search, and display operations
- Centralized business logic

**Status**: COMPLETED

### Requirement 6: Search Functionality ✅
**Implementation:**
```java
public ArrayList<Book> searchBooks(String keyword) {
    // Searches by title, author, or genre
    // Case-insensitive search
}
```
**Status**: COMPLETED

### Requirement 7: Validation for Book Availability ✅
**Implementation:**
- Checks availability before borrowing
- Updates availability status
- Prevents double-borrowing

**Status**: COMPLETED

### Requirement 8: Menu-Driven Interface ✅
**Implementation:**
- 9 menu options
- Input validation
- User-friendly prompts
- Clear output formatting

**Status**: COMPLETED

---

## 🎯 Features Implemented

### Core Features:

#### 1. **Book Management**
- ✅ Add new books to the library
- ✅ Display all books
- ✅ Display only available books
- ✅ Search books by title, author, or genre
- ✅ Track book availability status

#### 2. **Member Management**
- ✅ Register new members
- ✅ Display all members
- ✅ Track borrowed books per member
- ✅ Member information display

#### 3. **Borrowing System**
- ✅ Borrow books with availability check
- ✅ Return books with validation
- ✅ Update book availability automatically
- ✅ Track which member borrowed which book

#### 4. **Search & Display**
- ✅ Keyword-based search
- ✅ Case-insensitive search
- ✅ Multi-field search (title/author/genre)
- ✅ Formatted information display

#### 5. **User Interface**
- ✅ Menu-driven console interface
- ✅ Input validation
- ✅ Clear success/error messages
- ✅ Sample data pre-loaded for testing

### Additional Features:

#### 6. **Data Management**
- ✅ Sample data loading for testing
- ✅ Dynamic ArrayList storage
- ✅ Efficient search algorithms

#### 7. **Error Handling**
- ✅ Member not found validation
- ✅ Book not found validation
- ✅ Availability validation
- ✅ Invalid input handling

---

## 📸 Screenshots

### Screenshot 1: Main Menu
```
==================================================
=== LIBRARY MANAGEMENT SYSTEM ===
==================================================
1. Add New Book
2. Register New Member
3. Display All Books
4. Display Available Books
5. Search Books
6. Borrow Book
7. Return Book
8. Display All Members
9. Exit
==================================================
Enter your choice: 
```

### Screenshot 2: Adding a New Book
```
=== ADD NEW BOOK ===
Enter ISBN: 978-3-16-148410-0
Enter Title: Java Programming Guide
Enter Author: John Smith
Enter Genre: Programming
✅ Book added successfully!
```

### Screenshot 3: Displaying All Books
```
=== ALL BOOKS ===
ISBN: 978-3-16-148410-0
Title: Java Programming Guide
Author: John Smith
Genre: Programming
Status: Available
----------------------------------------
ISBN: 978-0-262-03384-8
Title: Introduction to Algorithms
Author: Thomas Cormen
Genre: Computer Science
Status: Available
----------------------------------------
```

### Screenshot 4: Searching Books
```
=== SEARCH BOOKS ===
Enter search keyword: Java

Search Results:
ISBN: 978-3-16-148410-0
Title: Java Programming Guide
Author: John Smith
Genre: Programming
Status: Available
----------------------------------------
ISBN: 978-0-13-468599-1
Title: Effective Java
Author: Joshua Bloch
Genre: Programming
Status: Borrowed
----------------------------------------
```

### Screenshot 5: Borrowing a Book
```
=== BORROW BOOK ===
Enter Member ID: M001
Enter Book ISBN: 978-3-16-148410-0
✅ Book borrowed successfully!
Member: Alice Johnson
Book: Java Programming Guide
```

### Screenshot 6: Displaying All Members
```
=== ALL MEMBERS ===
Member ID: M001
Name: Alice Johnson
Contact: alice@email.com
Books Borrowed: 1
Borrowed Books:
  - Java Programming Guide
----------------------------------------
Member ID: M002
Name: Bob Smith
Contact: bob@email.com
Books Borrowed: 0
----------------------------------------
```

### Screenshot 7: Returning a Book
```
=== RETURN BOOK ===
Enter Member ID: M001
Enter Book ISBN: 978-3-16-148410-0
✅ Book returned successfully!
Member: Alice Johnson
Book: Java Programming Guide
```

---

## 💪 Challenges Faced

### Challenge 1: Managing Book-Member Relationships
**Problem**: Ensuring proper synchronization between book availability and member's borrowed books list.

**Solution**:
- Implemented `borrowBook()` and `returnBook()` methods in Member class
- These methods automatically update book availability
- Used boolean returns to indicate success/failure

### Challenge 2: Search Functionality
**Problem**: Implementing flexible search across multiple fields.

**Solution**:
- Created a single search method that checks title, author, and genre
- Used `toLowerCase()` for case-insensitive matching
- Used `contains()` for partial matching

### Challenge 3: Input Validation
**Problem**: Handling invalid user inputs gracefully.

**Solution**:
- Created `getIntInput()` helper method
- Added null checks for member and book lookups
- Provided clear error messages

### Challenge 4: Data Persistence
**Problem**: No database available for data storage.

**Solution**:
- Used `loadSampleData()` method to populate initial data
- Explained limitation in documentation
- Suggested future enhancement with file I/O or database

### Challenge 5: Package Organization
**Problem**: Organizing code in a logical structure.

**Solution**:
- Adopted 3-tier architecture (models, management, ui)
- Separated concerns clearly
- Made code modular and maintainable

---

## 🚀 Future Enhancements

### Potential Improvements:

1. **Data Persistence**
    - Save data to files (CSV, JSON, or XML)
    - Load data on application startup
    - Database integration (MySQL, SQLite)

2. **Due Dates and Fines**
    - Track due dates for borrowed books
    - Calculate late fees
    - Send overdue notifications

3. **Advanced Search**
    - Filter by genre
    - Filter by availability
    - Sort results (by title, author, date)

4. **User Roles**
    - Admin vs regular user permissions
    - Authentication system
    - Different access levels

5. **GUI Interface**
    - JavaFX or Swing GUI
    - Web-based interface
    - Mobile app

6. **Reporting**
    - Generate borrowing history reports
    - Popular books report
    - Member activity report

7. **Book Reservations**
    - Allow members to reserve borrowed books
    - Queue system for popular books

8. **Multiple Copies**
    - Support multiple copies of same book
    - Track individual copy availability

---

## 👨‍💻 Developer Information

**Author**: Divya Narayani G  
**Email**: dhivyanarayani24@gmail.com

**GitHub**: https://github.com/DivyaNarayani24

**Date**: January 2026  
**Course**: Object-Oriented Programming  
**Institution**: Sri Manakula Vinayagar Engineering College

---

## 📄 License

This project is created for educational purposes as part of an internship assignment.

---

## 🙏 Acknowledgments

- Java Documentation
- IntelliJ IDEA IDE
- Object-Oriented Programming principles
- Course instructors and mentors

---

## 📞 Contact

For questions or feedback, please contact:
- Email: dhivyanarayani24@gmail.com

---

**Last Updated**: January 31, 2026