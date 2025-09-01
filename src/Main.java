import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        System.out.println("\ud83d\udcda Welcome to the Library Management System!");

        while (true) {
            System.out.println("\n1. Add Book");
            System.out.println("2. Register User");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Show Available Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(title, author));
                    break;
                case 2:
                    System.out.print("Enter User Name: ");
                    String name = sc.nextLine();
                    library.registerUser(new User(name));
                    break;
                case 3:
                    System.out.print("Enter User Name: ");
                    String userName = sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String bookTitle = sc.nextLine();
                    library.issueBook(userName, bookTitle);
                    break;
                case 4:
                    System.out.print("Enter User Name: ");
                    String returnUser = sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String returnTitle = sc.nextLine();
                    library.returnBook(returnUser, returnTitle);
                    break;
                case 5:
                    library.showAvailableBooks();
                    break;
                case 6:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
