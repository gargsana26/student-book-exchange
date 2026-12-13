package model;

public class Rating {

    private int ratingId;
    private int sellerId;
    private int studentId;
    private int rating;
    private String review;

    // Constructor
    public Rating(int ratingId, int sellerId, int studentId,
                  int rating, String review) {

        this.ratingId = ratingId;
        this.sellerId = sellerId;
        this.studentId = studentId;
        this.rating = rating;
        this.review = review;
    }

    // Getters
    public int getRatingId() {
        return ratingId;
    }

    public int getSellerId() {
        return sellerId;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getRating() {
        return rating;
    }

    public String getReview() {
        return review;
    }

    // Display rating
    public void displayRating() {
        System.out.println("Seller ID: " + sellerId);
        System.out.println("Rating: " + rating + "/5");
        System.out.println("Review: " + review);
    }
}
