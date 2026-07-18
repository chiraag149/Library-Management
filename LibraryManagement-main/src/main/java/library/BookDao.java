package library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDao {
    public List<Book> findAll(String keyword) throws SQLException {
        List<Book> books = new ArrayList<>();
        String search = keyword == null ? "" : keyword.trim();
        String sql = """
                SELECT id, isbn, title, author, category, publication_year, availability
                FROM books
                WHERE ? = ''
                   OR isbn LIKE ?
                   OR title LIKE ?
                   OR author LIKE ?
                   OR category LIKE ?
                ORDER BY title
                """;

        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            String pattern = "%" + search + "%";
            statement.setString(1, search);
            statement.setString(2, pattern);
            statement.setString(3, pattern);
            statement.setString(4, pattern);
            statement.setString(5, pattern);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    books.add(mapBook(resultSet));
                }
            }
        }

        return books;
    }

    public void insert(Book book) throws SQLException {
        String sql = """
                INSERT INTO books (isbn, title, author, category, publication_year, availability)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            fillStatement(statement, book);
            statement.executeUpdate();
        }
    }

    public void update(Book book) throws SQLException {
        String sql = """
                UPDATE books
                SET isbn = ?, title = ?, author = ?, category = ?, publication_year = ?, availability = ?
                WHERE id = ?
                """;

        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            fillStatement(statement, book);
            statement.setInt(7, book.getId());
            statement.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM books WHERE id = ?";

        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }

    private void fillStatement(PreparedStatement statement, Book book) throws SQLException {
        statement.setString(1, book.getIsbn());
        statement.setString(2, book.getTitle());
        statement.setString(3, book.getAuthor());
        statement.setString(4, book.getCategory());
        statement.setInt(5, book.getPublicationYear());
        statement.setString(6, book.getAvailability());
    }

    private Book mapBook(ResultSet resultSet) throws SQLException {
        return new Book(
                resultSet.getInt("id"),
                resultSet.getString("isbn"),
                resultSet.getString("title"),
                resultSet.getString("author"),
                resultSet.getString("category"),
                resultSet.getInt("publication_year"),
                resultSet.getString("availability")
        );
    }
}
