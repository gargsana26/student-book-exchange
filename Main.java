import java.util.Scanner;

import model.Student;
import model.Book;
import model.ExchangeRequest;
import manager.StudentManager;
import manager.BookManager;
import manager.ExchangeManager;
import manager.RatingManager;
import utility.DBConnection;

public class Main {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        // Fail early with a clear message if the database is not configured.
        try (java.sql.Connection ignored = DBConnection.getConnection()) {
            System.out.println("Connected to StudentBookExchange database.");
        } catch (java.sql.SQLException e) {
            System.out.println("Database connection is not ready: " + e.getMessage());
            System.out.println("Follow README.md to configure config/db.properties and add the JDBC driver in lib/.");
            return;
        }

        StudentManager studentManager = new StudentManager();
        BookManager bookManager = new BookManager();
        ExchangeManager exchangeManager = new ExchangeManager();
        RatingManager ratingManager = new RatingManager();

        while (true) {
            System.out.println("\n===== STUDENT BOOK EXCHANGE SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. Login Student");
            System.out.println("3. Exit");
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1:
                    int id = readInt("Student ID: ");
                    String name = readText("Name: ");
                    String email = readText("Email: ");
                    String password = readText("Password: ");
                    int semester = readIntInRange("Semester (1 or above): ", 1, 20);
                    studentManager.registerStudent(new Student(id, name, email, password, semester));
                    break;
                case 2:
                    String loginEmail = readText("Email: ");
                    String loginPassword = readText("Password: ");
                    Student loggedIn = studentManager.login(loginEmail, loginPassword);
                    if (loggedIn != null) {
                        System.out.println("Welcome, " + loggedIn.getName());
                        studentMenu(loggedIn, bookManager, exchangeManager, ratingManager);
                    }
                    break;
                case 3:
                    System.out.println("Thank you for using the system!");
                    SC.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please select 1, 2 or 3.");
            }
        }
    }

    private static void studentMenu(Student loggedIn, BookManager bookManager,
                                    ExchangeManager exchangeManager, RatingManager ratingManager) {
        boolean logout = false;
        while (!logout) {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search by Subject");
            System.out.println("4. Search by Author");
            System.out.println("5. Search by Semester");
            System.out.println("6. Send Exchange Request");
            System.out.println("7. View My Exchange Requests");
            System.out.println("8. Accept/Reject Request");
            System.out.println("9. Submit Rating");
            System.out.println("10. View Ratings for a Student");
            System.out.println("11. Logout");
            int option = readInt("Enter choice: ");

            switch (option) {
                case 1:
                    int bookId = readInt("Book ID: ");
                    String title = readText("Title: ");
                    String author = readText("Author: ");
                    String subject = readText("Subject: ");
                    int bookSemester = readIntInRange("Semester: ", 1, 20);
                    double price = readNonNegativeDouble("Price: ");
                    String condition = readText("Condition: ");
                    String type = readChoice("Type (SALE/EXCHANGE): ", "SALE", "EXCHANGE");
                    bookManager.addBook(new Book(bookId, title, author, subject, bookSemester,
                            price, condition, type, loggedIn.getStudentId()));
                    break;
                case 2:
                    bookManager.displayBooks();
                    break;
                case 3:
                    bookManager.searchBySubject(readText("Enter Subject: "));
                    break;
                case 4:
                    bookManager.searchByAuthor(readText("Enter Author: "));
                    break;
                case 5:
                    bookManager.searchBySemester(readIntInRange("Enter Semester: ", 1, 20));
                    break;
                case 6:
                    bookManager.displayBooks();
                    int requestedBookId = readInt("Enter Book ID to request: ");
                    Book requestedBook = bookManager.findBookById(requestedBookId);
                    if (requestedBook == null) {
                        System.out.println("Book not found!");
                    } else if (!"AVAILABLE".equalsIgnoreCase(requestedBook.getStatus())) {
                        System.out.println("Book is no longer available!");
                    } else if (requestedBook.getSellerId() == loggedIn.getStudentId()) {
                        System.out.println("You cannot request your own book!");
                    } else {
                        int requestId = (int) (System.currentTimeMillis() % Integer.MAX_VALUE);
                        ExchangeRequest request = new ExchangeRequest(requestId, requestedBookId,
                                loggedIn.getStudentId(), requestedBook.getSellerId());
                        exchangeManager.sendRequest(request);
                    }
                    break;
                case 7:
                    exchangeManager.displayRequests(loggedIn.getStudentId());
                    break;
                case 8:
                    exchangeManager.displayRequests(loggedIn.getStudentId());
                    int reqId = readInt("Enter Request ID: ");
                    int statusChoice = readInt("1. Accept  2. Reject: ");
                    if (statusChoice == 1) {
                        exchangeManager.updateStatus(reqId, "ACCEPTED", loggedIn.getStudentId());
                    } else if (statusChoice == 2) {
                        exchangeManager.updateStatus(reqId, "REJECTED", loggedIn.getStudentId());
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;
                case 9:
                    int ratingId = (int) (System.currentTimeMillis() % Integer.MAX_VALUE);
                    int sellerId = readInt("Student ID of the person you are rating: ");
                    int rating = readIntInRange("Rating (1-5): ", 1, 5);
                    String review = readText("Review: ");
                    ratingManager.addRating(ratingId, sellerId, loggedIn.getStudentId(), rating, review);
                    break;
                case 10:
                    ratingManager.displayRatingsForSeller(readInt("Student ID: "));
                    break;
                case 11:
                    logout = true;
                    System.out.println("Logged out successfully!");
                    break;
                default:
                    System.out.println("Invalid choice! Please select 1 to 11.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SC.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty. Try again.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SC.nextLine().trim();
            try { return Integer.parseInt(value); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid whole number."); }
        }
    }

    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) return value;
            System.out.println("Enter a value between " + min + " and " + max + ".");
        }
    }

    private static double readNonNegativeDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(SC.nextLine().trim());
                if (Double.isFinite(value) && value >= 0) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a valid non-negative amount.");
        }
    }

    private static String readChoice(String prompt, String first, String second) {
        while (true) {
            String value = readText(prompt).toUpperCase();
            if (first.equals(value) || second.equals(value)) return value;
            System.out.println("Please enter " + first + " or " + second + ".");
        }
    }
}
