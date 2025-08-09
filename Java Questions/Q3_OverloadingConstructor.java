
class Book{
   public String title;
   public String author;
    public double price;

    public Book() {
        this.title="Science";
        this.author="Einstein";
        this.price=110.67;
    }


    public Book(String title,String author){
        this.author=author;
        this.title=title;
        this.price=00;
    }

    public Book(String title,String author,double price){
        this.author=author;
        this.title=title;
         this.price=price;
    }
    
}
public class Q3_OverloadingConstructor {
    public static void main(String[] args) {
       Book book1=new Book();
       System.out.println("\nDetails of book 1");
       System.out.println(book1.author);
       System.out.println(book1.title);
       System.out.println(book1.price);
       
       Book book3=new Book("clean code","rajnish");
       System.out.println("\ndetails of book2");
       System.out.println(book3.author);
       System.out.println(book3.title);
       System.out.println(book3.price);

       Book book2=new Book("java","darwin",1000.22);
       System.out.println("\ndetails of book3");
       System.out.println(book2.author);
       System.out.println(book2.title);
       System.out.println(book2.price);
       
    }
}
