package Book;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;

    public Book(String title, String author, String isbn, int publicationYear) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
    }

    public String getIsbn() { return isbn; }

    public void displayInfo() {
        System.out.println(title + " by " + author + " (" + publicationYear + ") - ISBN: " + isbn);
    }
}
