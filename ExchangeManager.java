package manager;

import model.ExchangeRequest;
import utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ExchangeManager {
    public void sendRequest(ExchangeRequest request) {
        String sql = "INSERT INTO exchange_requests (request_id, book_id, requester_id, seller_id, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, request.getRequestId());
            statement.setInt(2, request.getBookId());
            statement.setInt(3, request.getRequesterId());
            statement.setInt(4, request.getSellerId());
            statement.setString(5, request.getStatus());
            statement.executeUpdate();
            System.out.println("Exchange request sent successfully!");
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) System.out.println("This request ID already exists.");
            else if (e.getErrorCode() == 1452) System.out.println("Book or student record was not found.");
            else System.out.println("Could not send request: " + e.getMessage());
        }
    }

    public void displayRequests(int studentId) {
        String sql = "SELECT request_id, book_id, requester_id, seller_id, status FROM exchange_requests WHERE requester_id = ? OR seller_id = ? ORDER BY request_id";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            statement.setInt(2, studentId);
            try (ResultSet result = statement.executeQuery()) {
                boolean found = false;
                while (result.next()) {
                    found = true;
                    ExchangeRequest request = new ExchangeRequest(result.getInt("request_id"),
                            result.getInt("book_id"), result.getInt("requester_id"), result.getInt("seller_id"));
                    request.setStatus(result.getString("status"));
                    request.displayRequest();
                    System.out.println("----------------------");
                }
                if (!found) System.out.println("No exchange requests found for your account.");
            }
        } catch (SQLException e) { System.out.println("Could not load requests: " + e.getMessage()); }
    }

    public void updateStatus(int requestId, String status, int studentId) {
        if (!"ACCEPTED".equals(status) && !"REJECTED".equals(status)) {
            System.out.println("Invalid request status.");
            return;
        }
        String findSql = "SELECT book_id, seller_id, status FROM exchange_requests WHERE request_id = ? FOR UPDATE";
        String updateRequestSql = "UPDATE exchange_requests SET status = ? WHERE request_id = ?";
        String updateBookSql = "UPDATE books SET status = 'EXCHANGED' WHERE book_id = ? AND status = 'AVAILABLE'";

        try (Connection connection = DBConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement find = connection.prepareStatement(findSql)) {
                find.setInt(1, requestId);
                try (ResultSet result = find.executeQuery()) {
                    if (!result.next()) {
                        connection.rollback();
                        System.out.println("Request not found.");
                        return;
                    }
                    int bookId = result.getInt("book_id");
                    int sellerId = result.getInt("seller_id");
                    String currentStatus = result.getString("status");
                    if (sellerId != studentId) {
                        connection.rollback();
                        System.out.println("Only the seller can update this request!");
                        return;
                    }
                    if (!"PENDING".equals(currentStatus)) {
                        connection.rollback();
                        System.out.println("This request has already been processed.");
                        return;
                    }
                    if ("ACCEPTED".equals(status)) {
                        try (PreparedStatement updateBook = connection.prepareStatement(updateBookSql)) {
                            updateBook.setInt(1, bookId);
                            if (updateBook.executeUpdate() == 0) {
                                connection.rollback();
                                System.out.println("Book is no longer available; request was not accepted.");
                                return;
                            }
                        }
                    }
                    try (PreparedStatement updateRequest = connection.prepareStatement(updateRequestSql)) {
                        updateRequest.setString(1, status);
                        updateRequest.setInt(2, requestId);
                        updateRequest.executeUpdate();
                    }
                    connection.commit();
                    System.out.println("Request status updated successfully!");
                }
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException e) { System.out.println("Could not update request: " + e.getMessage()); }
    }
}
