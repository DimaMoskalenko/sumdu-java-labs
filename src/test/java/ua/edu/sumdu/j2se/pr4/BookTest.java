package ua.edu.sumdu.j2se.pr4;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/** Тести для ієрархії з 5 класів у Практичній роботі №8. */
class BookTest {

    @Test
    void shouldSupportFiveClassHierarchyInSingleArrayList() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Clean Code", "Robert C. Martin", 2008, 42.50,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK));
        books.add(new EBook("Effective Java", "Joshua Bloch", 2018, 34.99,
                "978-0134685991", "Addison-Wesley", BookGenre.ARCHITECTURE, 10.5, "EPUB"));
        books.add(new PaperBook("Design Patterns", "Erich Gamma", 1994, 55.00,
                "978-0201633610", "Addison-Wesley", BookGenre.ARCHITECTURE, BookFormat.HARDCOVER, 395, 720.0));
        books.add(new AudioBook("Clean Architecture", "Robert C. Martin", 2017, 29.00,
                "978-0134494166", "Prentice Hall", BookGenre.ARCHITECTURE, 240.0, "M4B", "Narrator", 510));
        books.add(new ReferenceBook("ISO/IEC Guide", "ISO", 2020, 120.00,
                "978-0000000001", "ISO Press", BookGenre.SCIENCE, BookFormat.HARDCOVER, 180, 600.0, "REF-2020", "Tech-A"));

        assertEquals(5, books.size());
        assertTrue(books.get(3).describe().contains("[AudioBook]"));
        assertTrue(books.get(4).describe().contains("[ReferenceBook]"));
    }

    @Test
    void shouldThrowOnInvalidAudioOrReferenceFields() {
        assertThrows(IllegalArgumentException.class, () ->
                new AudioBook("T", "A", 2020, 10.0, "ISBN", "Pub", BookGenre.SCIENCE, 5.0, "MP3", "", 10));
        assertThrows(IllegalArgumentException.class, () ->
                new ReferenceBook("T", "A", 2020, 10.0, "ISBN", "Pub", BookGenre.SCIENCE, BookFormat.HARDCOVER, 100, 300.0, "", "Hall"));
    }
}
