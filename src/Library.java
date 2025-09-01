import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void registerUser(User user) {
        users.add(user);
        System.out.println("User registered successfully!");
    }

    public void issueBook(String userName, String title) {
        for (User user : users) {
            if (user.getName().equalsIgnoreCase(userName)) {
                for (Book book : books) {
                    if (book.getTitle().equalsIgnoreCase(title) && !book.isIssued()) {
                        book.issueBook();
                        System.out.println("Book issued successfully to " + userName + "!");
                        return;
                    }
                }
            }
        }
        System.out.println("Book not available or user not registered!");
    }

    public void returnBook(String userName, String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title) && book.isIssued()) {
                book.returnBook();
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Book not found or not issued!");
    }

    public void showAvailableBooks() {
        System.out.println("Available Books in Library:");
        for (Book book : books) {
            if (!book.isIssued()) {
                System.out.println("- " + book);
            }
        }
    }
}
