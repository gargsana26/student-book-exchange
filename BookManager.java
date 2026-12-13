package manager;

import model.Book;
import utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookManager {
    private static final String SELECT_COLUMNS =
            "SELECT book_id, title, author, subject, semester, price, book_condition, exchange_type, seller_id, status FROM books ";

    public void addBook(Book book) {
        String sql = "INSERT INTO books (book_id, title, author, subject, semester, price, book_condition, exchange_type, seller_id, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, book.getBookId());
            statement.setString(2, book.getTitle());
            statement.setString(3, book.getAuthor());
            statement.setString(4, book.getSubject());
            statement.setInt(5, book.getSemester());
            statement.setDouble(6, book.getPrice());
            statement.setString(7, book.getCondition());
            statement.setString(8, book.getExchangeType().toUpperCase());
            statement.setInt(9, book.getSellerId());
            statement.setString(10, book.getStatus());
            statement.executeUpdate();
            System.out.println("Book added successfully!");
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) System.out.println("A book with this ID already exists.");
            else if (e.getErrorCode() == 1452) System.out.println("Seller ID does not exist. Please log in with a registered student account.");
            else System.out.println("Could not add book: " + e.getMessage());
        }
    }

    public void displayBooks() {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_COLUMNS + "ORDER BY book_id");
             ResultSet result = statement.executeQuery()) {
            if (!result.isBeforeFirst()) {
                System.out.println("No books available.");
                return;
            }
            while (result.next()) mapBook(result).displayBook();
        } catch (SQLException e) {
            System.out.println("Could not load books: " + e.getMessage());
        }
    }

    public void searchBySubject(String subject) { search("subject", subject); }
    public void searchByAuthor(String author) { search("author", author); }

    private void search(String column, String value) {
        // column is selected only from the two fixed method values above.
        String sql = SELECT_COLUMNS + "WHERE LOWER(" + column + ") = LOWER(?) ORDER BY book_id";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, value);
            try (ResultSet result = statement.executeQuery()) {
                boolean found = false;
                while (result.next()) { mapBook(result).displayBook(); found = true; }
                if (!found) System.out.println("No books found.");
            }
        } catch (SQLException e) { System.out.println("Search failed: " + e.getMessage()); }
    }

    public void searchBySemester(int semester) {
        String sql = SELECT_COLUMNS + "WHERE semester = ? ORDER BY book_id";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, semester);
            try (ResultSet result = statement.executeQuery()) {
                boolean found = false;
                while (result.next()) { mapBook(result).displayBook(); found = true; }
                if (!found) System.out.println("No books found.");
            }
        } catch (SQLException e) { System.out.println("Search failed: " + e.getMessage()); }
    }

    public Book findBookById(int bookId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_COLUMNS + "WHERE book_id = ?")) {
            statement.setInt(1, bookId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) return mapBook(result);
            }
        } catch (SQLException e) { System.out.println("Could not find book: " + e.getMessage()); }
        return null;
    }

    public void updateBookStatus(int bookId, String status) {
        String sql = "UPDATE books SET status = ? WHERE book_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, status.toUpperCase());
            statement.setInt(2, bookId);
            if (statement.executeUpdate() == 0) System.out.println("Book not found.");
        } catch (SQLException e) { System.out.println("Could not update book: " + e.getMessage()); }
    }

    private Book mapBook(ResultSet result) throws SQLException {
        Book book = new Book(result.getInt("book_id"), result.getString("title"),
                result.getString("author"), result.getString("subject"), result.getInt("semester"),
                result.getDouble("price"), result.getString("book_condition"),
                result.getString("exchange_type"), result.getInt("seller_id"));
        book.setStatus(result.getString("status"));
        return book;
    }
}
