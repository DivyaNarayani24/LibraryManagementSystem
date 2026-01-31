package library.ui;

import library.management.Library;
import library.models.Book;
import library.models.Member;
import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {
    private static Library library = new Library();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadSampleData();

        while(true) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch(choice) {
                case 1: addNewBook(); break;
                case 2: registerNewMember(); break;
                case 3: library.displayAllBooks(); break;
                case 4: library.displayAvailableBooks(); break;
                case 5: searchBooks(); break;
                case 6: borrowBook(); break;
                case 7: returnBook(); break;
                case 8: library.displayAllMembers(); break;
                case 9:
                    System.out.println("\nThank you for using Library Management System!");
                    System.exit(0);
                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");
        System.out.println("=".repeat(50));
        System.out.println("1. Add New Book");
        System.out.println("2. Register New Member");
        System.out.println("3. Display All Books");
        System.out.println("4. Display Available Books");
        System.out.println("5. Search Books");
        System.out.println("6. Borrow Book");
        System.out.println("7. Return Book");
        System.out.println("8. Display All Members");
        System.out.println("9. Exit");
        System.out.println("=".repeat(50));
    }

    private static void addNewBook() {
        System.out.println("\n=== ADD NEW BOOK ===");
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        System.out.print("Enter Genre: ");
        String genre = scanner.nextLine();

        Book book = new Book(isbn, title, author, genre);
        library.addBook(book);
    }

    private static void registerNewMember() {
        System.out.println("\n=== REGISTER NEW MEMBER ===");
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Contact: ");
        String contact = scanner.nextLine();

        Member member = new Member(memberId, name, contact);
        library.addMember(member);
    }

    private static void searchBooks() {
        System.out.println("\n=== SEARCH BOOKS ===");
        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine();

        ArrayList<Book> results = library.searchBooks(keyword);

        if(results.isEmpty()) {
            System.out.println("No books found matching: " + keyword);
        } else {
            System.out.println("\nSearch Results:");
            for(Book book : results) {
                book.displayInfo();
            }
        }
    }

    private static void borrowBook() {
        System.out.println("\n=== BORROW BOOK ===");
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine();

        Member member = library.findMemberById(memberId);
        Book book = library.findBookByIsbn(isbn);

        if(member == null) {
            System.out.println("❌ Member not found!");
            return;
        }

        if(book == null) {
            System.out.println("❌ Book not found!");
            return;
        }

        if(member.borrowBook(book)) {
            System.out.println("✅ Book borrowed successfully!");
            System.out.println("Member: " + member.getName());
            System.out.println("Book: " + book.getTitle());
        } else {
            System.out.println("❌ Book is not available!");
        }
    }

    private static void returnBook() {
        System.out.println("\n=== RETURN BOOK ===");
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine();

        Member member = library.findMemberById(memberId);
        Book book = library.findBookByIsbn(isbn);

        if(member == null) {
            System.out.println("❌ Member not found!");
            return;
        }

        if(book == null) {
            System.out.println("❌ Book not found!");
            return;
        }

        if(member.returnBook(book)) {
            System.out.println("✅ Book returned successfully!");
            System.out.println("Member: " + member.getName());
            System.out.println("Book: " + book.getTitle());
        } else {
            System.out.println("❌ This book was not borrowed by this member!");
        }
    }

    private static void loadSampleData() {
        // Sample Books
        library.addBook(new Book("978-3-16-148410-0", "Java Programming Guide", "John Smith", "Programming"));
        library.addBook(new Book("978-0-262-03384-8", "Introduction to Algorithms", "Thomas Cormen", "Computer Science"));
        library.addBook(new Book("978-0-13-468599-1", "Effective Java", "Joshua Bloch", "Programming"));
        library.addBook(new Book("978-1-56619-909-4", "Clean Code", "Robert Martin", "Programming"));

        // Sample Members
        library.addMember(new Member("M001", "Alice Johnson", "alice@email.com"));
        library.addMember(new Member("M002", "Bob Smith", "bob@email.com"));

        System.out.println("✅ Sample data loaded!");
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while(!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Please enter a valid number: ");
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}