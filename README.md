# 📚 Library Management System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-Principles-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Complete-success?style=for-the-badge)

A comprehensive **Library Management System** built using Java and Object-Oriented Programming principles. This console-based application demonstrates encapsulation, abstraction, and proper class design while managing books, members, and library operations.

---

## 🎯 Project Overview

This project was developed as part of Week 3 internship assignment focusing on **Object-Oriented Programming Basics**. The system implements a complete library management solution with proper OOP principles, encapsulation, and basic library operations.

### Key Features:
- 📖 **Book Management**: Add, search, and display books
- 👥 **Member Management**: Register and manage library members
- 🔄 **Borrowing System**: Handle book borrowing and returns
- 🔍 **Search Functionality**: Search books by title, author, or genre
- ✅ **Validation**: Proper availability checks and error handling
- 🎨 **User-Friendly Interface**: Menu-driven console application

---

## 🏗️ System Architecture

```
┌─────────────────────────┐
│   Presentation Layer     │
│   (LibrarySystem.java)   │
└───────────┬─────────────┘
            │
┌───────────▼─────────────┐
│   Business Logic Layer   │
│     (Library.java)       │
└───────────┬─────────────┘
            │
┌───────────▼─────────────┐
│      Data Model Layer    │
│  (Book.java, Member.java)│
└─────────────────────────┘
```

---

## 📁 Project Structure

```
LibraryManagementSystem/
├── src/
│   └── library/
│       ├── models/
│       │   ├── Book.java           # Book entity with encapsulation
│       │   └── Member.java         # Member entity with borrowing logic
│       ├── management/
│       │   └── Library.java        # Library operations manager
│       └── ui/
│           └── LibrarySystem.java  # Main application with menu
├── docs/
│   ├── ClassDiagram.png
│   ├── UseCaseDiagram.png
│   └── Documentation.md            # Complete project documentation
├── .gitignore
└── README.md
```

---

## 🛠️ Technical Requirements Met

| Requirement | Status | Implementation |
|------------|--------|----------------|
| Book class with ISBN, title, author, genre, availability | ✅ | `Book.java` with all attributes |
| Member class with memberId, name, contact, borrowedBooks | ✅ | `Member.java` with ArrayList |
| Proper encapsulation (private fields + getters/setters) | ✅ | All classes use encapsulation |
| Borrow and return functionality | ✅ | `borrowBook()` and `returnBook()` methods |
| Library class to manage operations | ✅ | `Library.java` centralized management |
| Search functionality by title/author | ✅ | `searchBooks()` with multi-field search |
| Validation for book availability | ✅ | Availability checks before borrowing |
| Menu-driven interface | ✅ | 9 menu options with user interaction |

---

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- IntelliJ IDEA (recommended) or any Java IDE
- Git (for cloning the repository)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/DivyaNarayani24/LibraryManagementSystem.git
   cd LibraryManagementSystem
   ```

2. **Open in IntelliJ IDEA**
    - File → Open
    - Select the project folder
    - Wait for indexing to complete

3. **Configure JDK**
    - File → Project Structure → Project
    - Set SDK to Java 8 or higher

4. **Run the application**
    - Navigate to `src/library/ui/LibrarySystem.java`
    - Right-click → Run 'LibrarySystem.main()'

### Alternative: Command Line

```bash
# Navigate to src directory
cd src

# Compile
javac library/models/*.java library/management/*.java library/ui/*.java

# Run
java library.ui.LibrarySystem
```

---

## 💻 Usage

### Main Menu Options:

```
1. Add New Book          - Add books to library inventory
2. Register New Member   - Register new library members
3. Display All Books     - View complete book catalog
4. Display Available     - View only available books
5. Search Books          - Search by title/author/genre
6. Borrow Book          - Process book borrowing
7. Return Book          - Process book returns
8. Display All Members   - View registered members
9. Exit                 - Exit the application
```

### Sample Workflow:

1. **Start the application** - Sample data is pre-loaded
2. **Add a new book** - Option 1
3. **Register a member** - Option 2
4. **Search for books** - Option 5
5. **Borrow a book** - Option 6
6. **View borrowed books** - Option 8
7. **Return a book** - Option 7

---

## 📊 Class Diagrams

### Book Class
```
┌─────────────────────────┐
│         Book            │
├─────────────────────────┤
│ - isbn: String          │
│ - title: String         │
│ - author: String        │
│ - genre: String         │
│ - isAvailable: boolean  │
├─────────────────────────┤
│ + Book(...)             │
│ + getters/setters       │
│ + displayInfo()         │
└─────────────────────────┘
```

### Member Class
```
┌─────────────────────────────┐
│         Member              │
├─────────────────────────────┤
│ - memberId: String          │
│ - name: String              │
│ - contact: String           │
│ - borrowedBooks: ArrayList  │
├─────────────────────────────┤
│ + Member(...)               │
│ + borrowBook(Book): boolean │
│ + returnBook(Book): boolean │
│ + displayInfo()             │
└─────────────────────────────┘
```

### Library Class
```
┌───────────────────────────────────┐
│           Library                 │
├───────────────────────────────────┤
│ - books: ArrayList<Book>          │
│ - members: ArrayList<Member>      │
├───────────────────────────────────┤
│ + addBook(Book)                   │
│ + addMember(Member)               │
│ + findBookByIsbn(String): Book    │
│ + searchBooks(String): ArrayList  │
│ + displayAllBooks()               │
└───────────────────────────────────┘
```

---

## 🎯 OOP Principles Demonstrated

### 1. **Encapsulation**
- All class fields are `private`
- Access through public getters and setters
- Data hiding and controlled access

```java
private String isbn;
public String getIsbn() { return isbn; }
public void setIsbn(String isbn) { this.isbn = isbn; }
```

### 2. **Abstraction**
- Complex operations hidden behind simple methods
- Users don't need to know internal implementation

```java
public boolean borrowBook(Book book) {
    // Internal logic hidden
}
```

### 3. **Single Responsibility**
- Each class has one clear purpose
- Book handles book data
- Member handles member operations
- Library manages overall operations

### 4. **Separation of Concerns**
- UI layer (LibrarySystem)
- Business logic (Library)
- Data models (Book, Member)

---

## 📸 Screenshots

### Main Menu
![Main Menu](docs/screenshots/main_menu.png)

### Adding a Book
![Add Book](docs/screenshots/add_book.png)

### Search Results
![Search](docs/screenshots/search_books.png)

### Borrowing Operation
![Borrow](docs/screenshots/borrow_book.png)

---

## 🧪 Testing

The application includes sample data for testing:

### Pre-loaded Books:
- Java Programming Guide
- Introduction to Algorithms
- Effective Java
- Clean Code

### Pre-loaded Members:
- Alice Johnson (M001)
- Bob Smith (M002)

### Test Scenarios:
1. ✅ Add new book and verify display
2. ✅ Register member and check member list
3. ✅ Search books by keyword
4. ✅ Borrow available book
5. ✅ Try borrowing unavailable book (validation)
6. ✅ Return borrowed book
7. ✅ Display member's borrowed books

---

## 🐛 Known Limitations

- **No data persistence**: Data is lost when application closes
- **Console-based**: No graphical user interface
- **Single session**: No user authentication
- **No due dates**: Borrowed books don't have return deadlines
- **No fines**: No late fee calculation

---

## 🚀 Future Enhancements

- [ ] **File I/O**: Save/load data from files
- [ ] **Database Integration**: MySQL or SQLite
- [ ] **GUI**: JavaFX or Swing interface
- [ ] **Due Dates**: Track return deadlines
- [ ] **Fines**: Calculate late fees
- [ ] **Reservations**: Book reservation system
- [ ] **Reports**: Generate borrowing statistics
- [ ] **Multiple Copies**: Handle multiple copies of same book
- [ ] **User Authentication**: Login system with roles
- [ ] **Email Notifications**: Overdue reminders

---

## 📚 Documentation

Complete documentation is available in the `docs/` folder:
- **Full Documentation**: [Documentation.md](docs/Documentation.md)
- **Class Diagrams**: Visual representation of classes
- **UML Diagrams**: Use case and sequence diagrams
- **Architecture**: System design details

---

## 🤝 Contributing

This is an educational project. Suggestions and improvements are welcome!

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Open a Pull Request

---

## 📄 License

This project is created for educational purposes as part of an internship assignment.

---

## 👨‍💻 Author

G. Divya Narayani
- GitHub: https://github.com/DivyaNarayani24
- Email: dhivyanarayani24@gmail.com
- LinkedIn: https://www.linkedin.com/in/divya-narayani-a90529290/
---

## 🙏 Acknowledgments

- Course instructors for guidance
- Java documentation and community
- IntelliJ IDEA for the excellent IDE
- Object-Oriented Programming principles

---

## 📞 Contact

For questions or feedback:
- 📧 Email: dhivyanarayani24@gmail.com
---



**Last Updated**: January 31, 2026
