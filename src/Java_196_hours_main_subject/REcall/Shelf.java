package Java_196_hours_main_subject.REcall;

import java.util.*;

public class Shelf {
    private Map<Integer,Book> books_shelf = new HashMap<>();
    public static int book_counter = 0;

    public void addBook(Book bookToAdd){
    books_shelf.put(book_counter,bookToAdd);
    book_counter++;
    }

    public void showBooksAfter(Integer target_year){
        for (Book curr_book : books_shelf.values()){
            if (curr_book.getYear() > target_year){
                System.out.println(curr_book);
            }
        }
    }

    public void TheLastBook(){
        Integer year_counter = 0;
        for (Book curr_book : books_shelf.values()){
            if (curr_book.getYear() > year_counter){
                year_counter = curr_book.getYear();
            }
    }
        for (Book curr_book : books_shelf.values()){
            if (curr_book.getYear().equals(year_counter)){
                System.out.println(curr_book);
            }
        }
    }


    public List<Book> getSortedBooksByYear(){
        List<Book> sortedByAge = books_shelf.entrySet().stream()
                .map(e-> e.getValue())
                .sorted(Comparator.comparing(Book::getYear))
                .toList();

        return sortedByAge;
    }

    public Map<Integer, Book> getBooks_shelf() {
        return books_shelf;
    }

    public void setBooks_shelf(Map<Integer, Book> books_shelf) {
        this.books_shelf = books_shelf;
    }
}
