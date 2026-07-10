class Book {
    private String bookId;
    private String title;
    private Author author;
    private boolean isAvailable;

    public Book(String bookId, String title, Author author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public Author getAuthor() { return author; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { this.isAvailable = available; }

    public String toString() {
        return "Book[" + bookId + "] " + title + " by " + author + " | Available: " + isAvailable;
    }
}