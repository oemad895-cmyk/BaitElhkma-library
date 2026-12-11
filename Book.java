public class Book extends LibraryItem {
    private final String author;

    public Book(int catalogueId, String title, String author) {
        super(catalogueId, title);
        if (author == null || author.isBlank()) throw new IllegalArgumentException("Author cannot be blank.");
        this.author = author.trim();
    }

    public String getAuthor() { return author; }
    @Override public String getTypeName() { return "Book"; }
    @Override public double getDailyLateFee() { return 0.50; }
    @Override public String getExtraDetail() { return "Author: " + author; }
}
