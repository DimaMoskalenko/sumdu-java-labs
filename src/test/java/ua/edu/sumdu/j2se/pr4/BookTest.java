package ua.edu.sumdu.j2se.pr4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульні тести JUnit 5 для перевірки валідації та винятків класу Book.
 */
class BookTest {

    @Test
    void shouldThrowExceptionWhenInvalidValueInSetter() {
        Book book = new Book("Clean Code", "Robert C. Martin", 2008, 42.50,
                "978-0132350884", "Prentice Hall");

        assertThrows(IllegalArgumentException.class, () -> book.setPrice(-10.0));
        assertThrows(IllegalArgumentException.class, () -> book.setYear(0));
        assertThrows(IllegalArgumentException.class, () -> book.setTitle("   "));
    }

    @Test
    void shouldThrowExceptionWhenInvalidConstructorData() {
        assertThrows(IllegalArgumentException.class, () ->
                new Book("", "Author", -5, 10.0, "", "Publisher"));
    }

    @Test
    void shouldCreateValidBookAndCompareWithEquals() {
        Book b1 = new Book("Effective Java", "Joshua Bloch", 2018, 49.99,
                "978-0134685991", "Addison-Wesley");
        Book b2 = new Book("Effective Java", "Joshua Bloch", 2018, 49.99,
                "978-0134685991", "Addison-Wesley");

        assertEquals(b1, b2);
        assertEquals(b1.hashCode(), b2.hashCode());
    }
}
