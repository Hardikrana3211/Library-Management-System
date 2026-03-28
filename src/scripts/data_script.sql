USE LibraryDB;

-- Insert default books
INSERT INTO Books (title, author, quantity) VALUES
('To Kill a Mockingbird', 'Harper Lee', 5),
('1984', 'George Orwell', 3),
('The Great Gatsby', 'F. Scott Fitzgerald', 4),
('Pride and Prejudice', 'Jane Austen', 2),
('Moby Dick', 'Herman Melville', 3);


-- Insert default members
INSERT INTO Members (name, email, phone) VALUES
('John Doe', 'john.doe@example.com', '123-456-7890'),
('Jane Smith', 'jane.smith@example.com', '987-654-3210'),
('Alice Johnson', 'alice.johnson@example.com', '555-555-5555'),
('Bob Brown', 'bob.brown@example.com', '444-444-4444');



-- Issue some books to members
INSERT INTO IssuedBooks (book_id, member_id, issue_date) VALUES
(1, 1, CURDATE()), -- John Doe issues 'To Kill a Mockingbird'
(2, 2, CURDATE()), -- Jane Smith issues '1984'
(3, 3, CURDATE()); -- Alice Johnson issues 'The Great Gatsby'



-- Optionally, insert some return dates (if books are returned)
UPDATE IssuedBooks SET return_date = DATE_ADD(issue_date, INTERVAL 14 DAY) WHERE id = 1; -- John Doe returns 'To Kill a Mockingbird' after 14 days
UPDATE IssuedBooks SET return_date = DATE_ADD(issue_date, INTERVAL 7 DAY) WHERE id = 2;  -- Jane Smith returns '1984' after 7 days
