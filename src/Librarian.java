public class Librarian extends User {

    public Librarian(String librarianId, String name, String email) {
        super(librarianId, name, email);
    }

    // Librarian triggers actions on Library
    public void addBook(Library library, Book book) {
        library.addBook(book);
        System.out.println(name + " added book: " + book.getTitle());
    }

    public void removeBook(Library library, String bookId) {
        library.removeBook(bookId);
        System.out.println(name + " removed book ID: " + bookId);
    }
}