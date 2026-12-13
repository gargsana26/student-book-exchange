CREATE DATABASE IF NOT EXISTS StudentBookExchange;
USE StudentBookExchange;

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    semester INT NOT NULL CHECK (semester >= 1)
);

CREATE TABLE IF NOT EXISTS books (
    book_id INT PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    author VARCHAR(100) NOT NULL,
    subject VARCHAR(100) NOT NULL,
    semester INT NOT NULL CHECK (semester >= 1),
    price DECIMAL(10,2) NOT NULL CHECK (price >= 0),
    book_condition VARCHAR(50) NOT NULL,
    exchange_type VARCHAR(20) NOT NULL,
    seller_id INT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE',
    CONSTRAINT fk_books_seller FOREIGN KEY (seller_id) REFERENCES students(student_id),
    CONSTRAINT chk_books_type CHECK (UPPER(exchange_type) IN ('SALE', 'EXCHANGE')),
    CONSTRAINT chk_books_status CHECK (status IN ('AVAILABLE', 'EXCHANGED'))
);

CREATE TABLE IF NOT EXISTS exchange_requests (
    request_id INT PRIMARY KEY,
    book_id INT NOT NULL,
    requester_id INT NOT NULL,
    seller_id INT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    CONSTRAINT fk_requests_book FOREIGN KEY (book_id) REFERENCES books(book_id),
    CONSTRAINT fk_requests_requester FOREIGN KEY (requester_id) REFERENCES students(student_id),
    CONSTRAINT fk_requests_seller FOREIGN KEY (seller_id) REFERENCES students(student_id),
    CONSTRAINT chk_requests_status CHECK (status IN ('PENDING', 'ACCEPTED', 'REJECTED'))
);

CREATE TABLE IF NOT EXISTS ratings (
    rating_id INT PRIMARY KEY,
    seller_id INT NOT NULL,
    student_id INT NOT NULL,
    rating INT NOT NULL CHECK (rating BETWEEN 1 AND 5),
    review VARCHAR(500),
    CONSTRAINT fk_ratings_seller FOREIGN KEY (seller_id) REFERENCES students(student_id),
    CONSTRAINT fk_ratings_student FOREIGN KEY (student_id) REFERENCES students(student_id)
);
