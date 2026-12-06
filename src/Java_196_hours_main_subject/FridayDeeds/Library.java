package Java_196_hours_main_subject.FridayDeeds;

import java.util.ArrayList;
import java.util.Objects;

public class Library {
    public static ArrayList<Book> book_shelf = new ArrayList<>();

    public void returnBook(Book book){
        book_shelf.add(book);
    }

    public void borrowBook(Book book){
       boolean result = book_shelf.remove(book);
       if (result){
           System.out.println("Book was deleted");
       } else {
           System.out.println("This book is not being contained here,and wasn`t deleted");
       }
    }

    public static class LibraryHelper{
        public static Book searchBook(String name){
            for (Book book : book_shelf){
                if(Objects.equals(book.getLabel(), name)){
                    return book;
                } else {
                    throw new RuntimeException("Короче книги нет..");
                }
            }
            return null;
        }
    }

    public Book searchBookByGenre(Genres genre) throws BookUnavailableException {
        for (Book book : book_shelf){
            if(book.getGenre() == genre){
                return book;
            }
            else {
                throw new BookUnavailableException();
            }
        }
        return null;
    }

    public Book searchBookByGenreWithTroubles(Genres genre){
        BookSearchEngine bookSearchEngine = new BookSearchEngine() {
            @Override
            public Book findBooks(Genres genre) {
                for (Book book : book_shelf){
                    if(book.getGenre() == genre){
                        return book;
                    }
                    else {
                        throw new RuntimeException("Такого жанра даже не придумали..");
                    }
                }
                return null;
            }
        };
        return null;
    }
}
