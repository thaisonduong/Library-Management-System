import java.util.function.BiPredicate;

public class Main{
    public static void main(String[] args){
        Library library= new Library();

        Book book1= new Book("The Lord of the Rings", "J.R.R Tolkien", 1954);
        Book book2= new Book("Pride and Prejustice", "Jane Austen", 1813);
        Book book3= new Book("1984", "George Orwell", 1949);
        Book book4= new Book("To Kill a Mockingbird", "Harper Lee", 1960);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);

        System.out.println("All books in the library: ");
        library.listAllBook();

        System.out.println("\nIs '1984' available?");
        System.out.println(library.isBookAvailable(book3));

        book3.setAvailable(false);

        System.out.println("\nAfter borrowing '1984':");
        System.out.println(library.isBookAvailable(book3));

        library.removeBook(book2);

        System.out.println("\nAfter removing 'Pride and Prejudice':");
        library.listAllBook();

    }
}
