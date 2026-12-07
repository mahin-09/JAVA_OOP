
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;

class Books {

    int bookId;
    String bookName;
    String bookAuthor;
    String yearOfPub;
    float price;
    String status;

    Books(int bookId, String bookName, String bookAuthor,
          String yearOfPub, float price) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.yearOfPub = yearOfPub;
        this.price = price;
        this.status = "Available";
    }

    void AddNewBooks(ArrayList<Books> books, Books book) {
        books.add(book);
        System.out.println("Book added successfully");
    }

    void DeleteBooks(ArrayList<Books> books, int id) {

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).bookId == id) {
                books.remove(i);
                System.out.println("Book deleted");
                return;
            }
        }

        System.out.println("Book not found");
    }

    void DisplayBookDetails() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + bookAuthor);
        System.out.println("Year: " + yearOfPub);
        System.out.println("Price: " + price);
        System.out.println("Status: " + status);
    }

    void InquiryBook(ArrayList<Books> books, String name) {

        for (Books b : books) {
            if (b.bookName.equalsIgnoreCase(name)) {
                b.DisplayBookDetails();
                return;
            }
        }

        System.out.println("Book not found");
    }
}

class Librarian {

    int id;
    String name;

    Librarian(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void SearchBook(String name, ArrayList<Books> books) {

        for (Books b : books) {
            if (b.bookName.equalsIgnoreCase(name)) {
                System.out.println("Book found:");
                b.DisplayBookDetails();
                return;
            }
        }

        System.out.println("Book not found");
    }

    boolean VerifyMember(int userId, ArrayList<User> users) {

        for (User u : users) {
            if (u.userID == userId) {
                System.out.println("Member verified");
                return true;
            }
        }

        System.out.println("Member not found");
        return false;
    }

    void OrderBooks(Books book) {
        book.status = "Ordered";
        System.out.println("Book ordered successfully");
    }

    void SellBooks(Books book) {
        if (book.status.equals("Available")) {
            book.status = "Sold";
            System.out.println("Book sold successfully");
        } else {
            System.out.println("Book is not available");
        }
    }
}

class Publisher {

    int id;
    String name;
    String address;
    int phoneNo;

    Publisher(int id, String name, String address, int phoneNo) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phoneNo = phoneNo;
    }

    void AddPub(ArrayList<Publisher> publishers) {
        publishers.add(this);
        System.out.println("Publisher added");
    }

    void ModifyPub(String name, String address, int phoneNo) {
        this.name = name;
        this.address = address;
        this.phoneNo = phoneNo;
        System.out.println("Publisher information updated");
    }

    void DeletePub(ArrayList<Publisher> publishers) {
        publishers.remove(this);
        System.out.println("Publisher deleted");
    }

    void OrderStatus(Books book) {
        System.out.println("Current order status: " + book.status);
    }
}

class User {

    int userID;
    String userName;
    String userAddress;
    int phoneNo;

    User(int userID, String userName, String userAddress, int phoneNo) {
        this.userID = userID;
        this.userName = userName;
        this.userAddress = userAddress;
        this.phoneNo = phoneNo;
    }

    void ReturnBooks(Books book) {
        book.status = "Available";
        System.out.println("Book returned successfully");
    }

    int PayFine(Date dueDate) {

        Date today = new Date();

        if (today.after(dueDate)) {
            long difference = today.getTime() - dueDate.getTime();
            long days = TimeUnit.MILLISECONDS.toDays(difference);
            int fine = (int) (days * 10);

            System.out.println("Fine amount: " + fine);
            return fine;
        }

        System.out.println("No fine");
        return 0;
    }

    void AddNewUser(ArrayList<User> users) {
        users.add(this);
        System.out.println("New user added");
    }

    void DeleteUser(ArrayList<User> users) {
        users.remove(this);
        System.out.println("User deleted");
    }

    void UpdateDetails(String address, int phoneNo) {
        this.userAddress = address;
        this.phoneNo = phoneNo;
        System.out.println("User details updated");
    }

    void BookPurchase(Books book) {
        if (book.status.equals("Available")) {
            book.status = "Sold";
            System.out.println("Book purchased successfully");
        } else {
            System.out.println("Book is not available");
        }
    }
}

public class pp6 {

    public static void main(String[] args) {

        ArrayList<Books> books = new ArrayList<>();
        ArrayList<User> users = new ArrayList<>();
        ArrayList<Publisher> publishers = new ArrayList<>();

        Books b1 = new Books(101, "Java Programming",
                "James Gosling", "2022", 500);

        Books b2 = new Books(102, "C Programming",
                "Dennis Ritchie", "2020", 400);

        b1.AddNewBooks(books, b1);
        b2.AddNewBooks(books, b2);

        System.out.println("--------------------");

        User u1 = new User(1, "Rahim", "Sylhet", 123456789);
        u1.AddNewUser(users);

        System.out.println("--------------------");

        Librarian librarian = new Librarian(1, "Karim");

        librarian.SearchBook("Java Programming", books);

        System.out.println("--------------------");

        librarian.VerifyMember(1, users);

        System.out.println("--------------------");

        u1.BookPurchase(b1);

        System.out.println("--------------------");

        Publisher p1 = new Publisher(1, "ABC Publication",
                "Dhaka", 123456789);

        p1.AddPub(publishers);

        p1.OrderStatus(b2);

        System.out.println("--------------------");

        u1.UpdateDetails("Dhaka", 987654321);

        u1.ReturnBooks(b1);

        System.out.println("--------------------");

        b2.DisplayBookDetails();
    }
}
