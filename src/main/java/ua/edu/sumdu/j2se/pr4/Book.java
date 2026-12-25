package ua.edu.sumdu.j2se.pr4;

import java.util.Objects;

/**
 * Базовий клас книги для Практичної роботи №7 (Варіант 2).
 */
public class Book {

    private static final int MAX_YEAR = 2026;

    private String title;
    private String author;
    private int year;
    private double price;
    private String isbn;
    private String publisher;
    private BookGenre genre;
    private BookFormat format;

    /**
     * Створює об'єкт Book після перевірки вхідних параметрів.
     *
     * @param title     назва книги
     * @param author    автор книги
     * @param year      рік видання (1..2026)
     * @param price     ціна (&gt;= 0)
     * @param isbn      ISBN
     * @param publisher видавництво
     * @param genre     жанр книги
     * @param format    формат видання
     */
    public Book(String title, String author, int year, double price,
                String isbn, String publisher, BookGenre genre, BookFormat format) {
        setTitle(title);
        setAuthor(author);
        setYear(year);
        setPrice(price);
        setIsbn(isbn);
        setPublisher(publisher);
        setGenre(genre);
        setFormat(format);
    }

    /**
     * Конструктор копіювання.
     *
     * @param other вихідний об'єкт Book
     */
    public Book(Book other) {
        if (other == null) {
            throw new IllegalArgumentException("Об'єкт для копіювання не може бути null.");
        }
        this.title = other.title;
        this.author = other.author;
        this.year = other.year;
        this.price = other.price;
        this.isbn = other.isbn;
        this.publisher = other.publisher;
        this.genre = other.genre;
        this.format = other.format;
    }

    /** @return назва книги */
    public String getTitle() { return title; }

    /** @param title непорожня назва книги */
    public void setTitle(String title) {
        this.title = requireNonBlank(title, "Назва книги не може бути порожньою.");
    }

    /** @return автор книги */
    public String getAuthor() { return author; }

    /** @param author непорожній автор */
    public void setAuthor(String author) {
        this.author = requireNonBlank(author, "Автор книги не може бути порожнім.");
    }

    /** @return рік видання */
    public int getYear() { return year; }

    /** @param year рік видання (1..2026) */
    public void setYear(int year) {
        if (year <= 0 || year > MAX_YEAR) {
            throw new IllegalArgumentException("Рік видання має бути в межах 1.." + MAX_YEAR + ".");
        }
        this.year = year;
    }

    /** @return ціна книги */
    public double getPrice() { return price; }

    /** @param price ціна (&gt;= 0) */
    public void setPrice(double price) {
        if (Double.isNaN(price) || Double.isInfinite(price) || price < 0.0) {
            throw new IllegalArgumentException("Ціна не може бути від'ємною або некоректною.");
        }
        this.price = price;
    }

    /** @return ISBN */
    public String getIsbn() { return isbn; }

    /** @param isbn непорожній ISBN */
    public void setIsbn(String isbn) {
        this.isbn = requireNonBlank(isbn, "ISBN не може бути порожнім.");
    }

    /** @return видавництво */
    public String getPublisher() { return publisher; }

    /** @param publisher непорожнє видавництво */
    public void setPublisher(String publisher) {
        this.publisher = requireNonBlank(publisher, "Видавництво не може бути порожнім.");
    }

    /** @return жанр книги */
    public BookGenre getGenre() { return genre; }

    /** @param genre жанр книги */
    public void setGenre(BookGenre genre) {
        if (genre == null) {
            throw new IllegalArgumentException("Жанр книги не може бути null.");
        }
        this.genre = genre;
    }

    /** @return формат видання */
    public BookFormat getFormat() { return format; }

    /** @param format формат видання */
    public void setFormat(BookFormat format) {
        if (format == null) {
            throw new IllegalArgumentException("Формат видання не може бути null.");
        }
        this.format = format;
    }

    /**
     * Повертає короткий поліморфний опис книги.
     *
     * @return опис типу та назви
     */
    public String describe() {
        return "[Book] " + title + " — " + author + " (" + year + ")";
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
                + ", isbn='" + isbn + '\'' + ", publisher='" + publisher + '\''
                + ", genre=" + genre.getLabel() + ", format=" + format.getLabel() + '}';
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
                && Objects.equals(publisher, book.publisher)
                && genre == book.genre
                && format == book.format;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, year, price, isbn, publisher, genre, format);
    }
}
