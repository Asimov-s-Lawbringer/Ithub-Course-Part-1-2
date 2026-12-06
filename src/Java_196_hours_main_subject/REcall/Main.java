package Java_196_hours_main_subject.REcall;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Сыр","Крыса",1999);
        Book book2 = new Book("Сыр2","Крыса",2011);
        Book book4 = new Book("Сыр3","Крыса",2012);

        Shelf main_shelf = new Shelf();
        main_shelf.addBook(book1);
        main_shelf.addBook(book2);
        main_shelf.addBook(book4);

        main_shelf.showBooksAfter(2010);
        System.out.println("==============================================");
        main_shelf.TheLastBook();
        System.out.println("==============================================");
        System.out.println(main_shelf.getSortedBooksByYear());
    }
}
