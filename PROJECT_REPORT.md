# Part-B Study Project: Digital Library Management System

## Objective

The objective of this project is to design and implement a Java desktop application using Swing and JDBC. The application helps a librarian manage book records through a user-friendly graphical interface connected to a database.

## Problem Statement

Manual library record maintenance can be slow and error-prone. This project provides a digital system where book details can be stored, searched, modified, and removed efficiently.

## Modules

1. User Interface Module: Built with Java Swing. It contains forms, buttons, a search box, and a table view.
2. Database Module: Uses JDBC to connect Java with H2.
3. Data Access Module: Performs insert, update, delete, and search operations using prepared statements.
4. Validation Module: Ensures required fields and valid publication years before saving data.

## Database Design

Table name: `books`

| Column | Type | Description |
| --- | --- | --- |
| id | INTEGER | Primary key |
| isbn | TEXT | Unique book ISBN |
| title | TEXT | Book title |
| author | TEXT | Author name |
| category | TEXT | Subject/category |
| publication_year | INTEGER | Year of publication |
| availability | TEXT | Available, Issued, or Reserved |

## JDBC Operations

- `INSERT`: Adds new book records.
- `SELECT`: Retrieves all records or filtered search results.
- `UPDATE`: Modifies selected records.
- `DELETE`: Removes selected records.

## Conclusion

This project demonstrates object-oriented programming, Swing GUI development, event handling, JDBC connectivity, and database-backed CRUD operations in Java.
