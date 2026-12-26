package ua.edu.sumdu.j2se.pr4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Автотести JUnit 5 для перевірки власних винятків ЛР18.
 */
class LibraryExceptionTest {

    @Test
    void shouldThrowInvalidFieldValueExceptionForNegativePrice() {
        assertThrows(InvalidFieldValueException.class, () -> {
            new ConcreteBook("Clean Code", "Martin", 2008, -10.0,
                    "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK);
        });
    }

    @Test
    void shouldThrowInvalidFieldValueExceptionForInvalidYear() {
        assertThrows(InvalidFieldValueException.class, () -> {
            new ConcreteBook("Future Book", "Author", 3000, 25.0,
                    "978-0000000009", "Press", BookGenre.SCIENCE, BookFormat.HARDCOVER);
        });
    }

    @Test
    void shouldThrowObjectNotFoundExceptionWhenDeletingNonExistingBook() {
        Library library = new Library("Тестова бібліотека");
        Book book = new ConcreteBook("Clean Code", "Martin", 2008, 42.5,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK);

        assertThrows(ObjectNotFoundException.class, () -> {
            library.delete(book);
        });
    }

    @Test
    void shouldThrowObjectNotFoundExceptionWhenUpdatingNonExistingBook() {
        Library library = new Library("Тестова бібліотека");
        Book existing = new ConcreteBook("Clean Code", "Martin", 2008, 42.5,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK);
        Book updated = new ConcreteBook("Clean Code 2", "Martin", 2020, 50.0,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK);

        assertThrows(ObjectNotFoundException.class, () -> {
            library.update(existing, updated);
        });
    }
}
