5
import java.util.*;

public class Main {

    private static void banner(){
        System.out.println("\n\nLibrary Management System");
        System.out.println("1. Add Book");
        System.out.println("2. Add Member");
        System.out.println("3. Issue Book");
        System.out.println("4. Return Book");
        System.out.println("5. Display Books");
        System.out.println("6. Display Members");
        System.out.println("7. Exit");
    }

    public static void main(String[] args) {
        try
        {
            Library library = new Library();
            Scanner scanner = new Scanner(System.in);
            boolean running = true;


            while (running)
            {
                banner();
                System.out.print("\nEnter your choice: \n");
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter book title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter author name: ");
                        String author = scanner.nextLine();
                        System.out.print("Enter quantity: ");
                        int quantity = scanner.nextInt();
                        library.addBook(title, author, quantity);
                        break;
                    case 2:
                        System.out.print("Enter member name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter member email: ");
                        String email = scanner.nextLine();
                        System.out.print("Enter member phone: ");
                        String phone = scanner.nextLine();
                        library.addMember(name, email, phone);
                        break;
                    case 3:
                        System.out.print("Enter book ID: ");
                        int bookId = scanner.nextInt();
                        System.out.print("Enter member ID: ");
                        int memberId = scanner.nextInt();
                        library.issueBook(bookId, memberId);
                        break;
                    case 4:
                        System.out.print("Enter book ID: ");
                        int returnBookId = scanner.nextInt();
                        System.out.print("Enter member ID: ");
                        int returnMemberId = scanner.nextInt();
                        library.returnBook(returnBookId, returnMemberId);
                        break;
                    case 5:
                        library.displayBooks();
                        break;
                    case 6:
                        library.displayMembers();
                        break;
                    case 7:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }

            scanner.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
