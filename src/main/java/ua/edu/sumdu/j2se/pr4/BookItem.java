package ua.edu.sumdu.j2se.pr4;

import java.util.Objects;

/**
 * Клас-обгортка, який поєднує об'єкт Book та кількість його примірників у бібліотеці.
 */
public class BookItem {

    private final Book book;
    private Integer quantity;

    /**
     * Створює запис фонду бібліотеки.
     *
     * @param book     об'єкт книги
     * @param quantity кількість примірників (&gt; 0)
     */
    public BookItem(Book book, int quantity) {
        if (book == null) {
            throw new IllegalArgumentException("Книга не може бути null.");
        }
        this.book = book;
        setQuantity(quantity);
    }

    /** @return об'єкт книги */
    public Book getBook() {
        return book;
    }

    /** @return кількість примірників */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Встановлює кількість примірників.
     *
     * @param quantity нове значення (&gt; 0)
     */
    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Кількість примірників має бути більшою за 0.");
        }
        this.quantity = Integer.valueOf(quantity);
    }

    /**
     * Збільшує кількість примірників на задане значення.
     *
     * @param delta приріст (&gt; 0)
     */
    public void addQuantity(int delta) {
        if (delta <= 0) {
            throw new IllegalArgumentException("Приріст кількості має бути більшим за 0.");
        }
        this.quantity = Integer.valueOf(this.quantity.intValue() + delta);
    }

    @Override
    public String toString() {
        return book.describe() + " | Кількість: " + quantity + " | " + book;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookItem other)) return false;
        return Objects.equals(book, other.book);
    }

    @Override
    public int hashCode() {
        return Objects.hash(book);
    }
}
