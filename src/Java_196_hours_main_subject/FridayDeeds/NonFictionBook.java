package Java_196_hours_main_subject.FridayDeeds;

public class NonFictionBook extends Book {
    private final Genres genre = Genres.NON_FICTION;

    public NonFictionBook(String label, String author, String publication_date) {
        super(label, author, publication_date);
    }
    public void read(){
        System.out.println("Вы прочитали книгу с жанром - " + this.genre);
    }

    public Genres getGenre() {
        return genre;
    }
}
