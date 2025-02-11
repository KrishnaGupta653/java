import java.util.ArrayList;
import java.util.*;

class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean isAvailable;

    // Constructor to initialize a new book
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.isAvailable = true; // Book is available by default
    }

    // Getter methods
    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("The book \"" + title + "\" has been issued.");
        } else {
            System.out.println("The book \"" + title + "\" is already issued.");
        }
    }

    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("The book \"" + title + "\" has been returned.");
        } else {
            System.out.println("The book \"" + title + "\" is already available.");
        }
    }

    @Override
    public String toString() {
        return "Book[ISBN=" + isbn + ", Title=" + title + ", Author=" + author + ", Available=" + isAvailable + "]";
    }
}

class Library {
    private ArrayList<Book> books;
    public Library() {
        this.books = new ArrayList<>();
    }
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book \"" + book.getTitle() + "\" has been added to the library.");
    }
    public Book searchBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        System.out.println("Book with ISBN " + isbn + " not found.");
        return null;
    }

    // Method to search for a book by its title
    public Book searchBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        System.out.println("Book with title \"" + title + "\" not found.");
        return null;
    }

    // Method to issue a book
    public void issueBook(String isbn) {
        Book book = searchBookByIsbn(isbn);
        if (book != null) {
            book.issueBook();
        }
    }

    // Method to return a book
    public void returnBook(String isbn) {
        Book book = searchBookByIsbn(isbn);
        if (book != null) {
            book.returnBook();
        }
    }

    // Method to display all books in the library
    public void displayAllBooks() {
        System.out.println("Library Collection:");
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
public class LIB {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        // Add sample books
        library.addBook(new Book("1234", "The Great Gatsby", "F. Scott Fitzgerald"));
        library.addBook(new Book("5678", "To Kill a Mockingbird", "Harper Lee"));
        library.addBook(new Book("9101", "1984", "George Orwell"));

        // Display all books
        library.displayAllBooks(); 
        // Issue a book
        System.out.print("Enter ISBN to issue a book: ");
        String isbnIssue = sc.nextLine();
        library.issueBook(isbnIssue);

        // Return a book
        System.out.print("Enter ISBN to return a book: ");
        String isbnReturn = sc.nextLine();
        library.returnBook(isbnReturn);

        // Search a book by title
        System.out.print("Enter title to search a book: ");
        String titleSearch = sc.nextLine();
        Book foundBook = library.searchBookByTitle(titleSearch);
        if (foundBook != null) {
            System.out.println("Found Book: " + foundBook);
        }

        // Final list of all books
        library.displayAllBooks();

        sc.close();
    }
}