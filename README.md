![Java](https://img.shields.io/badge/Java-JDK%2017%2B-ED8B00?logo=openjdk&logoColor=white)
![UI](https://img.shields.io/badge/UI-Swing%20%2F%20AWT-4F46E5)
![Database](https://img.shields.io/badge/Database-MySQL-4479A1?logo=mysql&logoColor=white)
![Connectivity](https://img.shields.io/badge/Connectivity-JDBC-007396)
![Build](https://img.shields.io/badge/Build-Javac-2F6DB5?logo=java&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-10B981)

# University Management System (Java Swing + MySQL)

A desktop **University Management System** built in **Core Java (Swing & AWT)** with **MySQL (JDBC)** as a Semester 2 academic project for **Object Oriented Programming using Java (`CSET-109`)** at **Bennett University**.

---

## Features

- **Animated Splash Screen & Login**
  - Smoothly expanding splash screen that transitions to the admin login window.
  - Database-backed authentication using `PreparedStatement` and `JPasswordField`.
- **Student Management**
  - Add new students with auto-generated roll numbers (`00xxxx`), date-of-birth picker (`JDateChooser`), email/phone/percentage validation.
  - Search, view in `JTable`, print records, and update existing student details.
- **Faculty Management**
  - Add new faculty members with auto-generated employee IDs (`10xxxx`), qualification, and department.
  - Search, view in `JTable`, print records, and update existing faculty details.
- **Leave Management**
  - Apply for **Student** or **Faculty** leave with `Date From`, `Date To` (validated), and `Full Day` / `Half Day` duration.
  - Search and print student/faculty leave records.
- **Examination & Marks**
  - Enter 5 subjects and integer marks (`/100`) per student per semester inside a **SQL transaction** (supports updating existing semester records via `ON DUPLICATE KEY UPDATE`).
  - Browse students by clicking a table row in **Examination Results** and view formatted semester-wise mark sheets with automatic total and percentage calculation.
- **Utilities**
  - Quick-launch Windows Notepad and Calculator from the dashboard menu bar (gracefully handled on non-Windows OSes).

---

## Tech Stack

- **Language:** Java (JDK 17+ recommended; tested with OpenJDK 21)
- **GUI:** Java Swing & AWT
- **Database:** MySQL 8.0 via JDBC
- **Libraries (included in `lib/`):**
  - `mysql-connector-java-8.0.28.jar` — MySQL JDBC driver
  - `jcalendar-1.4.jar` — `JDateChooser` calendar widget
  - `rs2xml.jar` — `DbUtils.resultSetToTableModel()` for `JTable` binding

---

## Project Structure

```text
University-Management-System/
├── src/
│   ├── Splash.java                # Entry point — animated splash screen
│   ├── Login.java                 # Admin authentication window
│   ├── Project.java               # Main dashboard with menu bar
│   ├── Conn.java                  # Portable JDBC helper (env vars / config.properties)
│   ├── IconLoader.java            # Safe image loader with placeholder fallback
│   ├── AddStudent.java            # Add new student form
│   ├── AddTeacher.java            # Add new faculty form
│   ├── StudentDetail.java         # View / search / print students
│   ├── TeacherDetail.java         # View / search / print faculty
│   ├── UpdateStudent.java         # Update student record
│   ├── UpdateTeacher.java         # Update faculty record
│   ├── StudentLeave.java          # Student leave application
│   ├── FacultyLeave.java          # Faculty leave application
│   ├── StudentLeaveDetails.java   # View / search / print student leave logs
│   ├── FacultyLeaveDetails.java   # View / search / print faculty leave logs
│   ├── EnterMarks.java            # Transactional marks entry form
│   ├── ExaminationDetails.java    # Lookup students for exam results
│   └── Marks.java                 # Semester-wise mark sheet viewer
├── lib/                           # External runtime JAR dependencies
├── resources/icons/               # Optional custom UI images (see icons/README.md)
├── sql/schema.sql                 # MySQL database schema & demo login seed
├── docs/                          # Project presentation & synopsis
├── config.properties.example      # Template for local DB credentials
├── build.bat / run.bat            # Windows build & run scripts
├── build.sh / run.sh              # Linux/macOS build & run scripts
├── .gitignore
├── LICENSE
└── README.md
```

---

## Setup & Installation

### 1. Prerequisites

- **JDK 17 or newer** (`java -version` and `javac -version`)
- **MySQL Server 8.0** running locally (or reachable over network)

### 2. Create the Database

Run [sql/schema.sql](sql/schema.sql) in MySQL Workbench or from the command line:

```bash
mysql -u root -p < sql/schema.sql
```

This creates the `lms` database with 7 tables (`login`, `student`, `teacher`, `studentleave`, `facultyleave`, `subject`, `marks`) and seeds a local demo account:

- **Username:** `admin`
- **Password:** `admin123`

*(Change this password in the `login` table after setup.)*

### 3. Configure Database Credentials

Copy `config.properties.example` to `config.properties` and enter your MySQL password:

```bash
# Windows (CMD / PowerShell)
copy config.properties.example config.properties

# macOS / Linux
cp config.properties.example config.properties
```

Edit `config.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/lms?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
db.user=root
db.password=YOUR_LOCAL_MYSQL_PASSWORD
```

> `config.properties` is listed in `.gitignore` so your password is never committed to Git. You can alternatively set environment variables `DB_URL`, `DB_USER`, and `DB_PASSWORD` (these take priority over `config.properties`).

### 4. (Optional) Add Custom Images

The app works cleanly out of the box with styled placeholders. To display your own campus/UI images, drop them into `resources/icons/` using the names documented in [resources/icons/README.md](resources/icons/README.md):

- `splash.png` (1000×650)
- `login.png` (200×200)
- `main.png` (1500×700)
- `exam.jpg` (400×300)

---

## Build & Run

### Windows

```bat
build.bat
run.bat
```

### Linux / macOS

```bash
chmod +x build.sh run.sh
./build.sh
./run.sh
```

### Run Any Individual Window Directly

```bat
run.bat Login
run.bat Project
run.bat Conn
```

(`run.bat Conn` quickly tests your MySQL connection without launching the GUI.)

---

## Key Improvements & Fixes Over Original Submission

- Removed hardcoded MySQL root password from `Conn.java` (replaced with env vars / gitignored `config.properties`).
- Replaced hardcoded `C:\Project photos\...` paths with portable `IconLoader` supporting classpath/relative loading and graceful placeholders.
- Converted all SQL queries to parameterized `PreparedStatement`s (prevents SQL injection and handles apostrophes in inputs).
- Used `try-with-resources` with `AutoCloseable` `Conn` to avoid leaking database connections/statements.
- Added a SQL transaction in `EnterMarks.java` and fixed multi-semester display in `Marks.java` (added semester selector, SQL `JOIN`, total & percentage).
- Fixed duplicate dashboard bug in `ExaminationDetails.java` (Back button now closes the frame instead of opening a second `Project` window).
- Fixed `Login.java` closing on invalid password and switched `fieldpass` to `JPasswordField.getPassword()`.
- Replaced deprecated `Runtime.getRuntime().exec()` with `ProcessBuilder`.
- Added input validation across Add/Update/Leave/Marks forms and fixed typos (`"Bennett Univeristy"`, `"Marks Inserted Sucessfully"`).
- Parameterized `JComboBox<String>` and added `serialVersionUID` so compilation passes cleanly under `javac -Xlint:all`.
- Added `sql/schema.sql`, cross-platform build/run scripts, `.gitignore`, `LICENSE`, and documentation.

---

## Security Note

This is an academic desktop project intended for local demonstration. While SQL injection is mitigated via `PreparedStatement` and DB credentials are kept out of source control, passwords in the `login` table are stored as plain text for simplicity. In any production system, hash passwords with a modern algorithm such as BCrypt or Argon2.

---

## Contributors

**Team EdTech Pioneers — Bennett University (`CSET-109`, Semester 2)**

- **Ravish Aggarwal**
- **Ratnesh Kumar**
- **Shreyas Gupta**

Submitted to **Mr. Sachin Kumar**.

---

## License

Licensed under the [MIT License](LICENSE).
