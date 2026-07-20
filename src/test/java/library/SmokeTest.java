package library;

import java.util.List;

public class SmokeTest {
    public static void main(String[] args) throws Exception {
        Database.initialize();
        BookDao dao = new BookDao();
        String isbn = "TEST-" + System.currentTimeMillis();

        dao.insert(new Book(isbn, "Smoke Test Book", "Codex", "Testing", 2026, "Available"));
        List<Book> books = dao.findAll(isbn);
        if (books.size() != 1) {
            throw new IllegalStateException("Expected one inserted test book, found " + books.size());
        }

        dao.delete(books.get(0).getId());
        System.out.println("JDBC smoke test passed.");
    }
}
