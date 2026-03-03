package Project;

class Library
{
    String[] books;
    int num_of_books;
    int i;
    public Library(){
        this.books=new String[100];
        this.num_of_books=0;

    }

    public void addBook(String book)
    {
       if(num_of_books<books.length){
           books[num_of_books]=book;
           num_of_books++;
           System.out.format("%d) %s has been added.\n",num_of_books,book);
        }
       else{
           System.out.println("No available space...");
       }
        System.out.println();

    }

    public void issueBook(String book){
        System.out.println("issued books :");
        for(i=0;i<num_of_books;i++){

            if(books[i]==book)
            {
                System.out.println(books[i]);
               books[i]=null;

            }

        }
        System.out.println();
    }

    public void returnBook(String book)
{
       addBook(book);
}

public void showAvailableBooks(){
    if(num_of_books==0)
    {
        System.out.println("There is no books available");
    }
    else{
        System.out.println("Available books are:");
        for(i=0;i<num_of_books;i++){
            System.out.println(books[i]);
        }

    }
}



}

public class LibraryStore {
    public static void main(String[] args) {
        int choice;
        char option;
    Library store=new Library();
    store.addBook("Is Elon Musk a human or alien?");
    store.addBook("Is there life on Mars?");
    store.addBook("When will the space travel begin?");
    System.out.println("----------------------------------");


    store.showAvailableBooks();
        System.out.println("----------------------------------");

    store.issueBook("Is there life on Mars?");
        System.out.println("----------------------------------");

    store.showAvailableBooks();
        System.out.println("--------------------");

    store.returnBook("Is there life on Mars?");
        System.out.println("----------------------------------");

    store.showAvailableBooks();
    }
}
//
//class Library{
//    String books[];
//    int num_books;
//    int i;
//    public Library()
//    {
//        this.books=new String[100];
//        this.num_books=0;
//    }
//
//    public void showAvailableBooks()
//    {
//        if(num_books==0){
//
//            System.out.format("Books are not available");
//        }
//        else{
//
//            System.out.println("Available books are::");
//            for(i=0;i<num_books;i++)
//            {
//                System.out.println(books[i]);
//            }
//        }
//
//    }
//
//    public void addBook(String book){
//        if(num_books<books.length){
//            books[num_books]=book;
//            num_books++;
//            System.out.format("%d) -->%s has been added\n",num_books,book);
//        }
//    }
//
//    public void issuebook(String book)
//    {
//        for(i=0;i<num_books;i++)
//        {
//            if(books[i]==book)
//            {
//                System.out.println(book+" has been issued ");
//                num_books--;
//            }
//        }
//    }
//
//    public void returnBook(String book){
//        books[i]=book;
//        num_books++;
//        System.out.println(book+" has been returned back");
//    }
//
//}
//
//public class LibraryStore {
//    public static void main(String[] args) {
//        Library l=new Library();
//        l.addBook("Book 1");
//        l.addBook("Book 2");
//        l.addBook("Book 3");
//        l.addBook("Book 4");
//        System.out.println("--------------------------------------------------");
//
//        l.showAvailableBooks();
//        System.out.println("--------------------------------------------------");
//
//        l.issuebook("Book 3");
//        System.out.println("-----------------------------------------------------");
//
//        l.showAvailableBooks();
//        System.out.println("-----------------------------------------------------");
//
//        l.returnBook("Book 3");
//        System.out.println("-----------------------------------------------------");
//
//         l.showAvailableBooks();
//        System.out.println("-----------------------------------------------------");
//    }
//}