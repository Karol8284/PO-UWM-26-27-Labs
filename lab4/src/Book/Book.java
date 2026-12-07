package Book;

public class Book {
    protected String title;
    protected String author;
    protected int publicationYear;

    @Override
    public String toString() {
        return "Book{" +
            "title='" + title + '\'' +
            ", author='" + author + '\'' +
            ", publicationYear=" + publicationYear +
            '}';
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
}
