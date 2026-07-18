# Digital Library Management System

This is a Java Swing + JDBC study project for Part-B. It implements a simple library record system where a librarian can add, update, delete, search, and view books stored in a DBMS.

## Technologies

- Java Swing for the graphical user interface
- JDBC for database connectivity
- H2 as the local DBMS
- Prepared statements for safer database operations

## Features

- Add new book records
- Update selected records
- Delete selected records
- Search by ISBN, title, author, or category
- View all records in a table
- Automatic database/table creation on first run

## How to Run

1. Create a `lib` folder in this project if it does not already exist.
2. Download the H2 database jar:
   <https://h2database.com>
3. Rename the downloaded jar to `h2.jar`.
4. Place it at:
   `lib/h2.jar`
5. Run:

```powershell
.\run.ps1
```

If PowerShell blocks local scripts, run:

```powershell
powershell -ExecutionPolicy Bypass -File .\run.ps1
```

The application creates the local H2 database files automatically in the project folder.

## Open the Database in H2

When you run the app from this folder:

```text
C:\Users\rajat\Downloads\Digital-Library-Management-System
```

open the database with these H2 settings:

```text
JDBC URL: jdbc:h2:file:C:/Users/rajat/Downloads/Digital-Library-Management-System/library;AUTO_SERVER=TRUE
User Name: sa
Password:
```

Leave the password blank. The records are stored in `library.mv.db` in the same folder where you run the app.

## Course Outcome Mapping

- CO1: Uses classes, encapsulation, exception handling, and object-oriented design.
- CO2: Implements a Swing GUI with forms, tables, buttons, events, and validation.
- CO3: Uses JDBC with SQL statements for real-time database operations.


##
cd "c:\Users\chira\CODES\Java\LibraryManagement-main\LibraryManagement-main"
javac -d out src\main\java\library\*.java
java -cp "out;lib\h2.jar" library.LibraryApp
