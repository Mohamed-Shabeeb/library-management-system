import java.util.ArrayList;
import java.util.List;

public class Library {
    private String libraryName;
    private List<Book> books;
    private List<Member> members;

    public Library(String libraryName) {
        this.libraryName = libraryName;
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    // Add and remove books
    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(String bookId) {
        books.removeIf(b -> b.getBookId().equals(bookId));
    }

    // Register member
    public void registerMember(Member member) {
        members.add(member);
        System.out.println(member.getName() + " registered at " + libraryName);
    }

    // Search book by title
    public Book searchBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        System.out.println("Book not found: " + title);
        return null;
    }

    // Core borrow logic — all edge cases handled here
    public void borrowBook(String memberId, String bookId) {
        Member member = findMember(memberId);
        Book book = findBook(bookId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (!member.canBorrow()) {
            System.out.println(member.getName() +
                    " has reached the 3 book limit. Return a book first.");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("No copies of '" + book.getTitle() +
                    "' available right now.");
            return;
        }

        // All checks passed — borrow
        book.borrowCopy();
        member.addBorrowedBook(book);
        System.out.println(member.getName() +
                " successfully borrowed: " + book.getTitle());
    }

    // Core return logic
    public void returnBook(String memberId, String bookId) {
        Member member = findMember(memberId);
        Book book = findBook(bookId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (!member.hasBorrowed(bookId)) {
            System.out.println(member.getName() +
                    " never borrowed this book.");
            return;
        }

        // All checks passed — return
        member.removeBorrowedBook(bookId);
        book.returnCopy();
        System.out.println(member.getName() +
                " returned: " + book.getTitle());
    }

    // Helper methods
    private Member findMember(String memberId) {
        for (Member m : members) {
            if (m.getId().equals(memberId)) return m;
        }
        return null;
    }

    private Book findBook(String bookId) {
        for (Book b : books) {
            if (b.getBookId().equals(bookId)) return b;
        }
        return null;
    }

    public void showAllBooks() {
        System.out.println("\n--- Books in " + libraryName + " ---");
        for (Book b : books) {
            b.getDetails();
        }
    }
}