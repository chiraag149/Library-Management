package library;

public class Book {
    private int id;
    private String isbn;
    private String title;
    private String author;
    private String category;
    private int publicationYear;
    private String availability;

    public Book(int id, String isbn, String title, String author, String category, int publicationYear, String availability) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.publicationYear = publicationYear;
        this.availability = availability;
    }

    public Book(String isbn, String title, String author, String category, int publicationYear, String availability) {
        this(0, isbn, title, author, category, publicationYear, availability);
    }

    public int getId() {
        return id;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public String getAvailability() {
        return availability;
    }
}
