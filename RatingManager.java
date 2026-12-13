package manager;

import utility.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RatingManager {
    public void addRating(int ratingId, int sellerId, int studentId, int rating, String review) {
        if (rating < 1 || rating > 5) {
            System.out.println("Rating must be between 1 and 5.");
            return;
        }
        if (sellerId == studentId) {
            System.out.println("You cannot rate yourself.");
            return;
        }
        String sql = "INSERT INTO ratings (rating_id, seller_id, student_id, rating, review) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, ratingId);
            statement.setInt(2, sellerId);
            statement.setInt(3, studentId);
            statement.setInt(4, rating);
            statement.setString(5, review);
            statement.executeUpdate();
            System.out.println("Rating submitted successfully!");
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) System.out.println("This rating ID already exists.");
            else if (e.getErrorCode() == 1452) System.out.println("Seller or student ID does not exist.");
            else System.out.println("Could not submit rating: " + e.getMessage());
        }
    }

    public void displayRatingsForSeller(int sellerId) {
        String sql = "SELECT r.rating, r.review, r.student_id, s.name FROM ratings r JOIN students s ON r.student_id = s.student_id WHERE r.seller_id = ? ORDER BY r.rating_id DESC";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, sellerId);
            try (ResultSet result = statement.executeQuery()) {
                boolean found = false;
                while (result.next()) {
                    found = true;
                    System.out.println("Reviewer: " + result.getString("name") + " (ID: " + result.getInt("student_id") + ")");
                    System.out.println("Rating: " + result.getInt("rating") + "/5");
                    System.out.println("Review: " + result.getString("review"));
                    System.out.println("----------------------");
                }
                if (!found) System.out.println("No ratings found for this student.");
            }
        } catch (SQLException e) { System.out.println("Could not load ratings: " + e.getMessage()); }
    }
}
