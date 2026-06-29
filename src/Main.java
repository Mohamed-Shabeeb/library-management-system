public class Main {
    public static void main(String[] args) {

        // Setup
        Library library = new Library("City Library");
        Librarian librarian = new Librarian("L1", "Mr. Kumar", "kumar@lib.com");

        // Add books
        Book b1 = new Book("B001", "Clean Code", "Robert Martin", 2);
        Book b2 = new Book("B002", "System Design", "Alex Xu", 1);
        Book b3 = new Book("B003", "Effective Java", "Joshua Bloch", 3);

        librarian.addBook(library, b1);
        librarian.addBook(library, b2);
        librarian.addBook(library, b3);

        // Register members
        Member m1 = new Member("M001", "Shabeeb", "shabeeb@gmail.com");
        Member m2 = new Member("M002", "Ravi", "ravi@gmail.com");
        library.registerMember(m1);
        library.registerMember(m2);

        // Show all books
        library.showAllBooks();

        // Borrow
        System.out.println("\n--- Borrow Operations ---");
        library.borrowBook("M001", "B001");
        library.borrowBook("M001", "B002");
        library.borrowBook("M001", "B003");
        library.borrowBook("M001", "B001"); // 4th book — should fail

        // Ravi tries to borrow B002 — only 1 copy, already taken
        library.borrowBook("M002", "B002"); // should fail

        // Return
        System.out.println("\n--- Return Operations ---");
        library.returnBook("M001", "B002");
        library.borrowBook("M002", "B002"); // now should succeed

        // Edge case — return book never borrowed
        library.returnBook("M002", "B001");

        // Show borrowed
        System.out.println("\n--- Borrowed Books ---");
        m1.showBorrowedBooks();
        m2.showBorrowedBooks();
    }
}