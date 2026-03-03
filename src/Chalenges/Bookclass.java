package Chalenges;
// 51. create a book class for a library system
class Book{
    static int totalBooks=0;
    String title;
    String author;
    String isbn;
    boolean isBorrowed;
    Book( String title,String author,String isbn){
    this.title=title;
    this.author=author;
    this.isbn=isbn;
    totalBooks++;
    }

    Book(String isbn)
    {
        this("username","auss",isbn);
    }

    static int getTotalBooks(){
        return totalBooks;
    }
    public void borrowBooks(){
       if(isBorrowed){
           System.out.println("Book has been borrowed !");
       }else{
           this.isBorrowed=true;
           System.out.println("book is avaibale");
       }
    }
    public void returnBooks(){
        if(isBorrowed){
            this.isBorrowed=false;
            System.out.println("hope youy enjoyed thnak you");
        }
        else{
            System.out.println("Book is in library");
        }
    }


}



public class Bookclass {
    public static void main(String[] args) {
        Book b1=new Book("IamISBN");
        Book b2=new Book("IamISBN","atlas","okay");
        System.out.println(Book.getTotalBooks());
        b1.borrowBooks();
        b2.borrowBooks();
        b1.returnBooks();
        b2.returnBooks();

    }
}
