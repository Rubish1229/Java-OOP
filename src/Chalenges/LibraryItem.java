package Chalenges;

public class LibraryItem {
    private String itemId;

    private String title;
    private String author;

    public void checkout()
    {
        System.out.println("Checkout ...");
    }
    public void returnitem()
    {
        System.out.println("returnItem .....");
    }

    public class Book extends LibraryItem{
        int ISBN;
    }
    public class magazine extends LibraryItem{
        int issueNumber;
    }
    public class DVD extends LibraryItem{
        int duration;
    }
}
