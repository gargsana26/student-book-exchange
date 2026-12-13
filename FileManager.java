package utility;

import model.Student;
import model.Book;
import model.ExchangeRequest;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    // Save students
    public void saveStudents(ArrayList<Student> students) {

        try {
            new File("data").mkdirs();

            BufferedWriter writer = new BufferedWriter(
                new FileWriter("data/students.txt")
            );

            for (Student s : students) {
                writer.write(s.getStudentId() + "|" +
                             s.getName() + "|" +
                             s.getEmail() + "|" +
                             s.getPassword() + "|" +
                             s.getSemester());
                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving students.");
        }
    }

    // Load students
    public ArrayList<Student> loadStudents() {

        ArrayList<Student> students = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(
                new FileReader("data/students.txt")
            );

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                students.add(new Student(
                    Integer.parseInt(data[0]),
                    data[1],
                    data[2],
                    data[3],
                    Integer.parseInt(data[4])
                ));
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No previous student data found.");
        }

        return students;
    }

    // Save books
    public void saveBooks(ArrayList<Book> books) {

        try {
            new File("data").mkdirs();

            BufferedWriter writer = new BufferedWriter(
                new FileWriter("data/books.txt")
            );

            for (Book b : books) {
                writer.write(b.getBookId() + "|" +
                             b.getTitle() + "|" +
                             b.getAuthor() + "|" +
                             b.getSubject() + "|" +
                             b.getSemester() + "|" +
                             b.getPrice() + "|" +
                             b.getCondition() + "|" +
                             b.getExchangeType() + "|" +
                             b.getSellerId() + "|" +
                             b.getStatus());
                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving books.");
        }
    }

    // Load books
    public ArrayList<Book> loadBooks() {

        ArrayList<Book> books = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(
                new FileReader("data/books.txt")
            );

            String line;

            while ((line = reader.readLine()) != null) {
                String[] d = line.split("\\|", -1);

                Book b = new Book(
                    Integer.parseInt(d[0]), d[1], d[2],
                    d[3], Integer.parseInt(d[4]),
                    Double.parseDouble(d[5]), d[6],
                    d[7], Integer.parseInt(d[8])
                );

                b.setStatus(d[9]);
                books.add(b);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No previous book data found.");
        }

        return books;
    }

    // Save exchange requests
    public void saveRequests(ArrayList<ExchangeRequest> requests) {

        try {
            new File("data").mkdirs();

            BufferedWriter writer = new BufferedWriter(
                new FileWriter("data/requests.txt")
            );

            for (ExchangeRequest r : requests) {
                writer.write(r.getRequestId() + "|" +
                             r.getBookId() + "|" +
                             r.getRequesterId() + "|" +
                             r.getSellerId() + "|" +
                             r.getStatus());
                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving requests.");
        }
    }

    // Load exchange requests
    public ArrayList<ExchangeRequest> loadRequests() {

        ArrayList<ExchangeRequest> requests = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(
                new FileReader("data/requests.txt")
            );

            String line;

            while ((line = reader.readLine()) != null) {
                String[] d = line.split("\\|", -1);

                ExchangeRequest r = new ExchangeRequest(
                    Integer.parseInt(d[0]),
                    Integer.parseInt(d[1]),
                    Integer.parseInt(d[2]),
                    Integer.parseInt(d[3])
                );

                r.setStatus(d[4]);
                requests.add(r);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No previous request data found.");
        }

        return requests;
    }
}
