import java.util.ArrayList;
import java.util.List;

public class Member extends User {
    private List<Book> borrowedBooks;
    private static final int MAX_BORROW_LIMIT = 3;

    public Member(String memberId,String name,String email){
        super(memberId,name,email);
        this.borrowedBooks = new ArrayList<>();
    }

    public boolean canBorrow(){
        return borrowedBooks.size() < MAX_BORROW_LIMIT;
    }
    public void addBorrowedBook(Book book){
        borrowedBooks.add(book);
    }
    public boolean removeBorrowedBook(String bookId){
        return borrowedBooks.removeIf(b ->b.getBookId().equals(bookId));
    }
    public boolean hasBorrowed(String bookId){
        for(Book b : borrowedBooks){
            if(b.getBookId().equals(bookId)){
                return true;
            }
        }
        return false;
    }
    public void showBorrowedBooks(){
        if(borrowedBooks.isEmpty()){
            System.out.println(name + " has no borrowed books.");
            return;
        }
        System.out.println(name + "'s borrowed books:");
        for (Book b : borrowedBooks) {
            b.getDetails();
        }
    }

}
