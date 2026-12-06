package Java_196_hours_main_subject.FridayDeeds;

import java.util.Objects;

public class FictionBook extends Book {
    private final Genres genre = Genres.FICTION;
    public FictionBook(String label, String author, String publication_date) {
        super(label, author, publication_date);
    }

    public void read(){
        System.out.println("Вы прочитали книгу с жанром - " + this.genre);
    }

    public Genres getGenre() {
        return genre;
    }

    @Override
    public boolean equals(Object o) { //book.equals(book2)
        if (o == null || getClass() != o.getClass()) return false;
        FictionBook that = (FictionBook) o;
        return genre == that.genre && this.getLabel() == that.getLabel() && this.getAuthor() == that.getAuthor();
    }

    @Override
    public int hashCode() {
        return Objects.hash(genre,this.getLabel(),this.getAuthor());
    }
}
