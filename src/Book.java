public class Book {
    private String bookId;
    private String title;
    private String author;
    private int availablecopies;
    private int totalcopies;

    public Book(String bookId,String title,String author,int availablecopies){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.availablecopies = availablecopies;
        this.totalcopies = availablecopies;
    }
    public boolean borrowCopy(){
        if(availablecopies > 0){
            availablecopies--;
            return true;
        }
        return false;
    }
    public void returnCopy(){
        if(availablecopies < totalcopies){
            availablecopies++;
        }
    }
    public boolean isAvailable(){
        return availablecopies > 0;
    }
    public String getBookId(){ return bookId; }
    public String getTitle(){ return title; }
    public String getAuthor(){ return author; }

    public void getDetails(){
        System.out.println("Book [" + bookId + "]" + title + " by "+author + " | Available: " + availablecopies + "/" + totalcopies);
    }
}
