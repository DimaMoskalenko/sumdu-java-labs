package ua.edu.sumdu.j2se.pr4;

import java.util.Objects;

/**
 * Розширена модель книги з перевіркою вхідних даних та винятками IllegalArgumentException.
 */
public class Book {

    private static final int MAX_YEAR = 2026;

    private String title;
    private String author;
    private int year;
    private double price;
    private String isbn;
    private String publisher;

    /**
     * Створює об'єкт Book після перевірки всіх полів.
     *
     * @param title     непорожня назва книги
     * @param author    непорожній автор
     * @param year      рік видання (1..2026)
     * @param price     ціна (>= 0)
     * @param isbn      непорожній ISBN
     * @param publisher непорожнє видавництво
     * @throws IllegalArgumentException якщо хоча б один параметр некоректний
     */
    public Book(String title, String author, int year, double price, String isbn, String publisher) {
        setTitle(title);
        setAuthor(author);
        setYear(year);
        setPrice(price);
        setIsbn(isbn);
        setPublisher(publisher);
    }

    /** @return назва книги */
    public String getTitle() { return title; }

    /** @param title непорожня назва книги @throws IllegalArgumentException якщо порожня/null */
    public void setTitle(String title) {
        this.title = requireNonBlank(title, "Назва книги не може бути порожньою.");
    }

    /** @return автор книги */
    public String getAuthor() { return author; }

    /** @param author непорожній автор @throws IllegalArgumentException якщо порожній/null */
    public void setAuthor(String author) {
        this.author = requireNonBlank(author, "Автор книги не може бути порожнім.");
    }

    /** @return рік видання */
    public int getYear() { return year; }

    /** @param year рік видання (1..2026) @throws IllegalArgumentException якщо поза межами */
    public void setYear(int year) {
        if (year <= 0 || year > MAX_YEAR) {
            throw new IllegalArgumentException("Рік видання має бути в межах 1.." + MAX_YEAR + ".");
        }
        this.year = year;
    }

    /** @return ціна книги */
    public double getPrice() { return price; }

    /** @param price ціна (>= 0) @throws IllegalArgumentException якщо від'ємна або NaN/Infinity */
    public void setPrice(double price) {
        if (Double.isNaN(price) || Double.isInfinite(price) || price < 0.0) {
            throw new IllegalArgumentException("Ціна не може бути від'ємною або некоректною.");
        }
        this.price = price;
    }

    /** @return ISBN книги */
    public String getIsbn() { return isbn; }

    /** @param isbn непорожній ISBN @throws IllegalArgumentException якщо порожній/null */
    public void setIsbn(String isbn) {
        this.isbn = requireNonBlank(isbn, "ISBN не може бути порожнім.");
    }

    /** @return видавництво */
    public String getPublisher() { return publisher; }

    /** @param publisher непорожнє видавництво @throws IllegalArgumentException якщо порожнє/null */
    public void setPublisher(String publisher) {
        this.publisher = requireNonBlank(publisher, "Видавництво не може бути порожнім.");
    }

    private static String requireNonBlank(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(message);
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return "Book{" + "title='" + title + '\'' + ", author='" + author + '\''
                + ", year=" + year + ", price=" + price
                + ", isbn='" + isbn + '\'' + ", publisher='" + publisher + '\'' + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return year == book.year
                && Double.compare(book.price, price) == 0
                && Objects.equals(title, book.title)
                && Objects.equals(author, book.author)
                && Objects.equals(isbn, book.isbn)
                && Objects.equals(publisher, book.publisher);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, year, price, isbn, publisher);
    }
}
