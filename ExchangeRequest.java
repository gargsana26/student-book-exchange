package model;

public class ExchangeRequest {

    private int requestId;
    private int bookId;
    private int requesterId;
    private int sellerId;
    private String status;

    // Constructor
    public ExchangeRequest(int requestId, int bookId,
                           int requesterId, int sellerId) {

        this.requestId = requestId;
        this.bookId = bookId;
        this.requesterId = requesterId;
        this.sellerId = sellerId;
        this.status = "PENDING";
    }

    // Getters
    public int getRequestId() {
        return requestId;
    }

    public int getBookId() {
        return bookId;
    }

    public int getRequesterId() {
        return requesterId;
    }

    public int getSellerId() {
        return sellerId;
    }

    public String getStatus() {
        return status;
    }

    // Update status
    public void setStatus(String status) {
        this.status = status;
    }

    // Display request
    public void displayRequest() {
        System.out.println("Request ID: " + requestId);
        System.out.println("Book ID: " + bookId);
        System.out.println("Requester ID: " + requesterId);
        System.out.println("Seller ID: " + sellerId);
        System.out.println("Status: " + status);
    }
}
