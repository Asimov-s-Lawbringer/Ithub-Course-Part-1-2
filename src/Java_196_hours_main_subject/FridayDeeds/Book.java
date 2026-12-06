package Java_196_hours_main_subject.FridayDeeds;

public abstract class Book implements Readable{
    private String label;
    private String author;
    private String publication_date;
    private Genres genre;

    public Book(String label, String author, String publication_date) {
        this.label = label;
        this.author = author;
        this.publication_date = publication_date;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublication_date() {
        return publication_date;
    }

    public void setPublication_date(String publication_date) {
        this.publication_date = publication_date;
    }

    public Genres getGenre() {
        return genre;
    }
}
