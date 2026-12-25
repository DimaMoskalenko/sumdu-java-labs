package ua.edu.sumdu.j2se.pr4;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тести для класу-контейнера Library, обгортки BookItem та пошуку.
 */
class BookTest {

    @Test
    void shouldIncrementQuantityWhenAddingDuplicateBook() {
        Library library = new Library("Тест");
        Book b1 = new Book("Clean Code", "Robert C. Martin", 2008, 42.50,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK);
        Book b2 = new Book("Clean Code", "Robert C. Martin", 2008, 42.50,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK);

        library.addNewBook(b1, 2);
        library.addNewBook(b2, 3);

        assertEquals(1, library.getItems().size());
        assertEquals(Integer.valueOf(5), library.getItems().get(0).getQuantity());
    }

    @Test
    void shouldSearchWithoutMutatingLibraryCollection() {
        Library library = new Library("Тест");
        library.addNewBook(new Book("Clean Code", "Robert C. Martin", 2008, 42.50,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK), 1);
        library.addNewBook(new EBook("Effective Java", "Joshua Bloch", 2018, 34.99,
                "978-0134685991", "Addison-Wesley", BookGenre.ARCHITECTURE, 10.5, "EPUB"), 2);

        List<BookItem> byAuthor = library.findBooksByAuthor("martin");
        List<BookItem> byGenre = library.findBooksByGenre(BookGenre.ARCHITECTURE);
        List<BookItem> byPrice = library.findBooksByPriceRange(30.0, 50.0);

        assertEquals(1, byAuthor.size());
        assertEquals(1, byGenre.size());
        assertEquals(2, byPrice.size());
        assertEquals(2, library.getItems().size());
    }
}
