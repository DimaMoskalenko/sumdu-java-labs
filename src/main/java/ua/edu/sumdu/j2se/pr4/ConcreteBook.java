package ua.edu.sumdu.j2se.pr4;

/**
 * Конкретна базова книга для відновлення записів типу BOOK із файлу.
 */
public class ConcreteBook extends Book {

    public ConcreteBook(String title, String author, int year, double price,
                        String isbn, String publisher, BookGenre genre, BookFormat format) {
        super(title, author, year, price, isbn, publisher, genre, format);
    }
}
