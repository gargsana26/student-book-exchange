package model;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private String subject;
    private int semester;
    private double price;
    private String condition;
    private String exchangeType;
    private int sellerId;
    private String status;

    // Constructor
    public Book(int bookId, String title, String author,
                String subject, int semester, double price,
                String condition, String exchangeType, int sellerId) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.subject = subject;
        this.semester = semester;
        this.price = price;
        this.condition = condition;
        this.exchangeType = exchangeType;
        this.sellerId = sellerId;
        this.status = "AVAILABLE";
    }

    // Getters
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getSubject() {
        return subject;
    }

    public int getSemester() {
        return semester;
    }

    public double getPrice() {
        return price;
    }

    public String getCondition() {
        return condition;
    }

    public String getExchangeType() {
        return exchangeType;
    }

    public int getSellerId() {
        return sellerId;
    }

    public String getStatus() {
        return status;
    }

    // Update book status
    public void setStatus(String status) {
        this.status = status;
    }

    // Display book details
    public void displayBook() {
        System.out.println("\nBook ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Subject: " + subject);
        System.out.println("Semester: " + semester);
        System.out.println("Price: Rs. " + price);
        System.out.println("Condition: " + condition);
        System.out.println("Type: " + exchangeType);
        System.out.println("Status: " + status);
    }
}
