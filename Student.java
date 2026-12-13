package model;

public class Student {

    private int studentId;
    private String name;
    private String email;
    private String password;
    private int semester;

    // Constructor
    public Student(int studentId, String name, String email,
                   String password, int semester) {

        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.semester = semester;
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public int getSemester() {
        return semester;
    }

    // Display student details
    public void displayStudent() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Semester: " + semester);
    }
}
