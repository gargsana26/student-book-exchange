package manager;

import model.Student;
import utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentManager {
    public void registerStudent(Student student) {
        String sql = "INSERT INTO students (student_id, name, email, password, semester) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, student.getStudentId());
            statement.setString(2, student.getName());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getPassword());
            statement.setInt(5, student.getSemester());
            statement.executeUpdate();
            System.out.println("Student registered successfully!");
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("Registration failed: Student ID or email already exists.");
            } else if (e.getErrorCode() == 1452) {
                System.out.println("Registration failed because a related record was not found.");
            } else {
                System.out.println("Could not register student: " + e.getMessage());
            }
        }
    }

    public Student login(String email, String password) {
        String sql = "SELECT student_id, name, email, password, semester FROM students WHERE email = ? AND password = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            statement.setString(2, password);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    System.out.println("Login successful!");
                    return new Student(result.getInt("student_id"), result.getString("name"),
                            result.getString("email"), result.getString("password"), result.getInt("semester"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
        }
        System.out.println("Invalid email or password!");
        return null;
    }
}
