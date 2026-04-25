import java.util.*;
import java.util.Scanner;

class Book
{
    int id;
    String title;
    String author;

    public Book(int id, String title, String author)
    {
        this.id = id;
        this.title = title;
        this.author = author;

    }

    public void display()
    {
        System.out.println("ID"+id+ "| Title:"+title+ "| Author: "+author);

    }
}

class LibCatalog
{
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Book> books = new ArrayList();

    public static void addBook()
    {
        System.out.println("Enter Book ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter title:");
        String title = sc.nextLine();

        System.out.println("Enter Author:");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("book added successfully");

    }

    public static void searchBook()
    {
        System.out.println("Enter title or author to search:");
        sc.nextLine();
        String keyword  = sc.nextLine().toLowerCase();

        boolean found = false;

        for(Book b: books)
        {
            if(b.title.toLowerCase().contains(keyword)||
            b.author.toLowerCase().contains(keyword))
            {
                b.display();
                found = true;
            }
        }
        if(!found)
        {
            System.out.println("no Book added");

        }
    }

    public static void listBooks()
   {
    if(books.isEmpty())
    {
        System.out.println("no books available!!!!");
        return;
    }
    System.out.println("books list:");
    for(Book b : books)
    {
        b.display();
    }
   } 

   public static void main(String[] args)
   {
    int choice;

    do{
        System.out.println("Library Catalog Menu.........");
        System.out.println("1.Add book");
        System.out.println("2.Search book");
        System.out.println("3.list book");
        System.out.println("4.Exit");
        System.out.println("enter your choice:");

        choice = sc.nextInt();
         
        switch(choice)
        {
            case 1:
            addBook();
            break;

            case 2:
            searchBook();
            break;

            case 3:
            listBooks();
            break;

            case 4:
            System.out.println("thank you for using library system");
            break;

            default:
            System.out.println("Invalid Choice!!");




        }

    }
     while(choice!=4);
   }

}

