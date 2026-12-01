class Book {
    int bookId;
    String title, author;
    double price;

    static int count = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        count++;
    }
    
    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }

    void search(int id) {
        if (bookId == id) {
            System.out.println("Book found!");
            display();
        }
    }
    
    void search(String t) {
        if (title.equalsIgnoreCase(t)) {
            System.out.println("Book found!");
            display();
        }
    }

    Book costlier(Book b) {
        if (this.price >= b.price)
            return this;
        else
            return b;
    }
}

public class LabProgram2 {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java", "Herbert", 500);
        Book b2 = new Book(102, "Python", "Guido", 650);
        Book b3 = new Book(103, "C Programming", "Dennis", 400);

        
        b1.display();
        b2.display();
        b3.display();
        System.out.println("Searching by ID:");
        b2.search(102);

        System.out.println("Searching by Title:");
        b1.search("Java");
        Book result = b1.costlier(b2);

        System.out.println("Costlier Book:");
        result.display();

        System.out.println("Total Books: " + Book.count);
    }
}
