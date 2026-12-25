package ua.edu.sumdu.j2se.pr4;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тести для перевірки спадкування та поліморфізму в ArrayList.
 */
class BookTest {

    @Test
    void shouldStorePolymorphicBooksInSingleList() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Clean Code", "Robert C. Martin", 2008, 42.50,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK));
        books.add(new EBook("Effective Java", "Joshua Bloch", 2018, 34.99,
                "978-0134685991", "Addison-Wesley", BookGenre.ARCHITECTURE, 10.5, "EPUB"));
        books.add(new PaperBook("Design Patterns", "Erich Gamma", 1994, 55.00,
                "978-0201633610", "Addison-Wesley", BookGenre.ARCHITECTURE, BookFormat.HARDCOVER, 395, 720.0));

        assertEquals(3, books.size());
        assertTrue(books.get(1).describe().contains("[EBook]"));
        assertTrue(books.get(2).describe().contains("[PaperBook]"));
    }

    @Test
    void shouldThrowExceptionWhenInvalidDerivedFields() {
        assertThrows(IllegalArgumentException.class, () ->
                new EBook("Title", "Author", 2020, 10.0, "ISBN", "Pub", BookGenre.SCIENCE, -1.0, "PDF"));
        assertThrows(IllegalArgumentException.class, () ->
                new PaperBook("Title", "Author", 2020, 10.0, "ISBN", "Pub", BookGenre.SCIENCE, BookFormat.PAPERBACK, 0, 200.0));
    }
}
