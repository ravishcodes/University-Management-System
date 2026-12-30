-- ============================================================
-- University Management System (Bennett University - CSET-109)
-- MySQL 8.0 Database Schema
-- ============================================================

CREATE DATABASE IF NOT EXISTS lms;
USE lms;

-- 1. Authentication table
CREATE TABLE IF NOT EXISTS login (
    username VARCHAR(50)  NOT NULL,
    password VARCHAR(255) NOT NULL,
    PRIMARY KEY (username)
);

-- Seed a default local demo account (change this password after setup!)
INSERT IGNORE INTO login (username, password)
VALUES ('admin', 'admin123');

-- 2. Students table
-- Column order matches ExaminationDetails row selection (index 2 = rollno)
CREATE TABLE IF NOT EXISTS student (
    name      VARCHAR(100) NOT NULL,
    fname     VARCHAR(100) NOT NULL,
    rollno    VARCHAR(20)  NOT NULL,
    dob       VARCHAR(30)  NOT NULL,
    address   VARCHAR(255) NOT NULL,
    phone     VARCHAR(15)  NOT NULL,
    email     VARCHAR(120) NOT NULL,
    class_xii VARCHAR(10)  NOT NULL,
    course    VARCHAR(50)  NOT NULL,
    branch    VARCHAR(80)  NOT NULL,
    PRIMARY KEY (rollno)
);

-- 3. Faculty / Teachers table
CREATE TABLE IF NOT EXISTS teacher (
    name      VARCHAR(100) NOT NULL,
    fname     VARCHAR(100) NOT NULL,
    empid     VARCHAR(20)  NOT NULL,
    dob       VARCHAR(30)  NOT NULL,
    address   VARCHAR(255) NOT NULL,
    phone     VARCHAR(15)  NOT NULL,
    email     VARCHAR(120) NOT NULL,
    class_xii VARCHAR(10)  NOT NULL,
    course    VARCHAR(50)  NOT NULL,
    branch    VARCHAR(80)  NOT NULL,
    PRIMARY KEY (empid)
);

-- 4. Student Leave table
CREATE TABLE IF NOT EXISTS studentleave (
    id       INT          NOT NULL AUTO_INCREMENT,
    rollno   VARCHAR(20)  NOT NULL,
    datefrom VARCHAR(30)  NOT NULL,
    dateto   VARCHAR(30)  NOT NULL,
    duration VARCHAR(20)  NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_studentleave_student
        FOREIGN KEY (rollno) REFERENCES student(rollno)
        ON DELETE CASCADE
);

-- 5. Faculty Leave table
CREATE TABLE IF NOT EXISTS facultyleave (
    id       INT          NOT NULL AUTO_INCREMENT,
    empid    VARCHAR(20)  NOT NULL,
    datefrom VARCHAR(30)  NOT NULL,
    dateto   VARCHAR(30)  NOT NULL,
    duration VARCHAR(20)  NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_facultyleave_teacher
        FOREIGN KEY (empid) REFERENCES teacher(empid)
        ON DELETE CASCADE
);

-- 6. Subjects table (5 subjects per student per semester)
CREATE TABLE IF NOT EXISTS subject (
    rollno   VARCHAR(20)  NOT NULL,
    semester VARCHAR(30)  NOT NULL,
    subject1 VARCHAR(100) NOT NULL,
    subject2 VARCHAR(100) NOT NULL,
    subject3 VARCHAR(100) NOT NULL,
    subject4 VARCHAR(100) NOT NULL,
    subject5 VARCHAR(100) NOT NULL,
    PRIMARY KEY (rollno, semester),
    CONSTRAINT fk_subject_student
        FOREIGN KEY (rollno) REFERENCES student(rollno)
        ON DELETE CASCADE
);

-- 7. Marks table (5 marks out of 100 per student per semester)
CREATE TABLE IF NOT EXISTS marks (
    rollno   VARCHAR(20) NOT NULL,
    semester VARCHAR(30) NOT NULL,
    marks1   INT         NOT NULL,
    marks2   INT         NOT NULL,
    marks3   INT         NOT NULL,
    marks4   INT         NOT NULL,
    marks5   INT         NOT NULL,
    PRIMARY KEY (rollno, semester),
    CONSTRAINT fk_marks_student
        FOREIGN KEY (rollno) REFERENCES student(rollno)
        ON DELETE CASCADE
);
