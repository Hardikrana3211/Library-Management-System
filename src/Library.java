import java.sql.*;
import java.util.Scanner;

public class Library {

    private final Connection connection;

    public Library() throws SQLException {
        this.connection = DatabaseConnection.getConnection();
    }

    public void addBook(String title, String author, int quantity) throws SQLException {
        Scanner scanner = new Scanner(System.in);

        String query = "INSERT INTO Books (title, author, quantity) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setInt(3, quantity);
            stmt.executeUpdate();
        }

        System.out.println("\n\nPress 1 for MAIN MENU");
        int choice = scanner.nextInt();
    }

    public void addMember(String name, String email, String phone) throws SQLException {
        Scanner scanner = new Scanner(System.in);

        String query = "INSERT INTO Members (name, email, phone) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.executeUpdate();
        }

        System.out.println("\n\nPress 1 for MAIN MENU");
        int choice = scanner.nextInt();
    }

    public void issueBook(int bookId, int memberId) throws SQLException {
        Scanner scanner = new Scanner(System.in);

        String query = "INSERT INTO IssuedBooks (book_id, member_id, issue_date) VALUES (?, ?, CURDATE())";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, bookId);
            stmt.setInt(2, memberId);
            stmt.executeUpdate();

            updateBookQuantity(bookId, -1);
        }

        System.out.println("\n\nPress 1 for MAIN MENU");
        int choice = scanner.nextInt();
    }

    public void returnBook(int bookId, int memberId) throws SQLException {
        Scanner scanner = new Scanner(System.in);

        String query = "UPDATE IssuedBooks SET return_date = CURDATE() WHERE book_id = ? AND member_id = ? AND return_date IS NULL";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, bookId);
            stmt.setInt(2, memberId);
            stmt.executeUpdate();

            updateBookQuantity(bookId, 1);
        }

        System.out.println("\n\nPress 1 for MAIN MENU");
        int choice = scanner.nextInt();
    }

    private void updateBookQuantity(int bookId, int change) throws SQLException {
        String query = "UPDATE Books SET quantity = quantity + ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, change);
            stmt.setInt(2, bookId);
            stmt.executeUpdate();
        }
    }

    public void displayBooks() throws SQLException {
        Scanner scanner = new Scanner(System.in);

        String query = "SELECT * FROM Books";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                System.out.printf("ID: %d, Title: %s, Author: %s, Quantity: %d%n",
                        rs.getInt("id"), rs.getString("title"),
                        rs.getString("author"), rs.getInt("quantity"));
            }
        }
        System.out.println("\n\nPress 1 for MAIN MENU");
        int choice = scanner.nextInt();
    }

    public void displayMembers() throws SQLException {
        Scanner scanner = new Scanner(System.in);

        String query = "SELECT * FROM Members";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                System.out.printf("ID: %d, Name: %s, Email: %s, Phone: %s%n",
                        rs.getInt("id"), rs.getString("name"),
                        rs.getString("email"), rs.getString("phone"));
            }
        }

        System.out.println("\n\nPress 1 for MAIN MENU");
        int choice = scanner.nextInt();
    }
}
