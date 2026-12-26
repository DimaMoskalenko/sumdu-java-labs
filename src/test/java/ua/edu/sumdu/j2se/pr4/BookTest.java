package ua.edu.sumdu.j2se.pr4;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тести для критеріїв сортування Comparator у Library.
 */
class BookTest {

    @Test
    void shouldSortByTitlePriceAndYearUsingComparators() {
        Library library = new Library("Каталог");
        library.addNewBook(new ConcreteBook("Clean Code", "Martin", 2008, 42.5,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK), 1);
        library.addNewBook(new AudioBook("Clean Architecture", "Martin", 2017, 29.0,
                "978-0134494166", "Prentice Hall", BookGenre.ARCHITECTURE, 240.0, "M4B", "Narrator", 510), 1);
        library.addNewBook(new ReferenceBook("ISO Guide", "ISO", 2020, 120.0,
                "978-0000000001", "ISO Press", BookGenre.SCIENCE, BookFormat.HARDCOVER, 180, 600.0, "REF-1", "A"), 1);

        List<BookItem> byTitle = library.getSortedItems();
        assertEquals("Clean Architecture", byTitle.get(0).getBook().getTitle());

        List<BookItem> byPrice = library.getSortedByPriceAsc();
        assertEquals(29.0, byPrice.get(0).getBook().getPrice());
        assertEquals(120.0, byPrice.get(2).getBook().getPrice());

        List<BookItem> byYearDesc = library.getSortedByYearDesc();
        assertEquals(2020, byYearDesc.get(0).getBook().getYear());
        assertEquals(2008, byYearDesc.get(2).getBook().getYear());
    }
}
