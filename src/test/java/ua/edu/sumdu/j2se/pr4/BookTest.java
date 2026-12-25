package ua.edu.sumdu.j2se.pr4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Автотести JUnit 5 для перевірки копіювання, лічильника, enum та каталогу. */
class BookTest {

    @Test
    void shouldThrowExceptionWhenInvalidValueInSetter() {
        Book book = new Book("Clean Code", "Robert C. Martin", 2008, 42.50,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK);
        assertThrows(IllegalArgumentException.class, () -> book.setPrice(-10.0));
        assertThrows(IllegalArgumentException.class, () -> book.setYear(0));
        assertThrows(IllegalArgumentException.class, () -> book.setGenre(null));
    }

    @Test
    void shouldCopyBookAndIncrementStaticCounter() {
        int before = Book.getCreatedCount();
        Book original = new Book("Effective Java", "Joshua Bloch", 2018, 49.99,
                "978-0134685991", "Addison-Wesley", BookGenre.ARCHITECTURE, BookFormat.HARDCOVER);
        Book copy = new Book(original);
        assertEquals(original, copy);
        assertEquals(before + 2, Book.getCreatedCount());
    }

    @Test
    void shouldAggregateBooksInCatalog() {
        BookCatalog catalog = new BookCatalog("Тестовий каталог");
        Book b1 = new Book("Clean Code", "Robert C. Martin", 2008, 40.0,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK);
        catalog.addBook(b1);
        assertEquals(1, catalog.countByGenre(BookGenre.PROGRAMMING));
        assertEquals(40.0, catalog.calculateTotalPrice(), 0.001);
    }
}
