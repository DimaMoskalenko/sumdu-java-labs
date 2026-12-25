package ua.edu.sumdu.j2se.pr4;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тести пошуку в колекції Book без зміни її структури.
 */
class BookTest {

    @Test
    void shouldSearchBooksWithoutMutatingCollection() {
        List<Book> books = new ArrayList<>();
        Book b1 = new Book("Clean Code", "Robert C. Martin", 2008, 42.50,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK);
        Book b2 = new EBook("Effective Java", "Joshua Bloch", 2018, 34.99,
                "978-0134685991", "Addison-Wesley", BookGenre.ARCHITECTURE, 10.5, "EPUB");
        Book b3 = new ReferenceBook("ISO Guide", "ISO", 2020, 120.00,
                "978-0000000001", "ISO Press", BookGenre.SCIENCE, BookFormat.HARDCOVER, 180, 600.0, "REF-1", "A");
        books.add(b1);
        books.add(b2);
        books.add(b3);

        List<Book> byAuthor = BookDriver.findBooksByAuthor(books, "martin");
        List<Book> byGenre = BookDriver.findBooksByGenre(books, BookGenre.SCIENCE);
        List<Book> byPrice = BookDriver.findBooksByPriceRange(books, 30.0, 50.0);

        assertEquals(1, byAuthor.size());
        assertEquals(1, byGenre.size());
        assertEquals(2, byPrice.size());
        assertEquals(3, books.size());
        assertEquals(b1, books.get(0));
    }
}
