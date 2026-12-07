
class Book {

    String title;
    String author;

    Book(String title) {
        this.title = title;
    }

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void showInfo() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
    }
}

public class pp5_contd {

    public static void main(String[] args) {

        Book b1 = new Book("Java Programming");

        Book b2 = new Book("Object Oriented Programming", "James");

        System.out.println("First Book:");
        b1.showInfo();

        System.out.println();

        System.out.println("Second Book:");
        b2.showInfo();
    }
}

