CREATE DATABASE IF NOT EXISTS online_exam;
USE online_exam;

CREATE TABLE IF NOT EXISTS admins (
 id INT PRIMARY KEY AUTO_INCREMENT,
 username VARCHAR(50) NOT NULL UNIQUE,
 password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS students (
 id INT PRIMARY KEY AUTO_INCREMENT,
 name VARCHAR(100) NOT NULL,
 email VARCHAR(120) NOT NULL UNIQUE,
 password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS questions (
 id INT PRIMARY KEY AUTO_INCREMENT,
 question TEXT NOT NULL,
 option_a VARCHAR(255) NOT NULL,
 option_b VARCHAR(255) NOT NULL,
 option_c VARCHAR(255) NOT NULL,
 option_d VARCHAR(255) NOT NULL,
 correct_option CHAR(1) NOT NULL
);

CREATE TABLE IF NOT EXISTS results (
 id INT PRIMARY KEY AUTO_INCREMENT,
 student_id INT NOT NULL,
 score INT NOT NULL,
 total INT NOT NULL,
 exam_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY (student_id) REFERENCES students(id)
);

INSERT IGNORE INTO admins(username,password) VALUES('admin','admin123');

INSERT INTO questions(question,option_a,option_b,option_c,option_d,correct_option)
SELECT 'Which language is used for Android development?','Java','HTML','CSS','SQL','A'
WHERE NOT EXISTS (SELECT 1 FROM questions);
