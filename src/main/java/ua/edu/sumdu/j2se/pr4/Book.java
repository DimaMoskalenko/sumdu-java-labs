package ua.edu.sumdu.j2se.pr4;

import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/**
 * Абстрактний базовий клас книги для Лабораторної роботи №16 (Варіант 2).
 * Реалізує Comparable та Identifiable.
 */
public abstract class Book implements Comparable<Book>, Identifiable {

    private static final int MAX_YEAR = 2026;

    private UUID uuid;
    private String title;
    private String author;
    private int year;
    private double price;
    private String isbn;
    private String publisher;
    private BookGenre genre;
    private BookFormat format;

    public Book(String title, String author, int year, double price,
                String isbn, String publisher, BookGenre genre, BookFormat format) {
        this.uuid = UUID.randomUUID();
        setTitle(title);
        setAuthor(author);
        setYear(year);
        setPrice(price);
        setIsbn(isbn);
        setPublisher(publisher);
        setGenre(genre);
        setFormat(format);
    }

    public Book(Book other) {
        if (other == null) {
            throw new IllegalArgumentException("Об'єкт для копіювання не може бути null.");
        }
        this.uuid = other.uuid != null ? other.uuid : UUID.randomUUID();
        this.title = other.title;
        this.author = other.author;
        this.year = other.year;
        this.price = other.price;
        this.isbn = other.isbn;
        this.publisher = other.publisher;
        this.genre = other.genre;
        this.format = other.format;
    }

    @Override
    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        if (uuid == null) {
            throw new IllegalArgumentException("UUID не може бути null.");
        }
        this.uuid = uuid;
    }

    public String getTitle() { return title; }

    public void setTitle(String title) {
        this.title = requireNonBlank(title, "Назва книги не може бути порожньою.");
    }

    public String getAuthor() { return author; }

    public void setAuthor(String author) {
        this.author = requireNonBlank(author, "Автор книги не може бути порожнім.");
    }

    public int getYear() { return year; }

    public void setYear(int year) {
        if (year <= 0 || year > MAX_YEAR) {
            throw new IllegalArgumentException("Рік видання має бути в межах 1.." + MAX_YEAR + ".");
        }
        this.year = year;
    }

    public double getPrice() { return price; }

    public void setPrice(double price) {
        if (Double.isNaN(price) || Double.isInfinite(price) || price < 0.0) {
            throw new IllegalArgumentException("Ціна не може бути від'ємною або некоректною.");
        }
        this.price = price;
    }

    public String getIsbn() { return isbn; }

    public void setIsbn(String isbn) {
        this.isbn = requireNonBlank(isbn, "ISBN не може бути порожнім.");
    }

    public String getPublisher() { return publisher; }

    public void setPublisher(String publisher) {
        this.publisher = requireNonBlank(publisher, "Видавництво не може бути порожнім.");
    }

    public BookGenre getGenre() { return genre; }

    public void setGenre(BookGenre genre) {
        if (genre == null) {
            throw new IllegalArgumentException("Жанр книги не може бути null.");
        }
        this.genre = genre;
    }

    public BookFormat getFormat() { return format; }

    public void setFormat(BookFormat format) {
        if (format == null) {
            throw new IllegalArgumentException("Формат видання не може бути null.");
        }
        this.format = format;
    }

    public String describeShort() {
        return getClass().getSimpleName() + ": " + title + " | UUID: " + uuid;
    }

    public String describe() {
        return "[Book] " + title + " — " + author + " (" + year + ") [UUID: " + uuid + "]";
    }

    @Override
    public int compareTo(Book other) {
        if (other == null) {
            return 1;
        }
        int cmp = this.title.toLowerCase(Locale.ROOT).compareTo(other.title.toLowerCase(Locale.ROOT));
        if (cmp != 0) {
            return cmp;
        }
        cmp = this.author.toLowerCase(Locale.ROOT).compareTo(other.author.toLowerCase(Locale.ROOT));
        if (cmp != 0) {
            return cmp;
        }
        cmp = Integer.compare(this.year, other.year);
        if (cmp != 0) {
            return cmp;
        }
        cmp = this.isbn.compareTo(other.isbn);
        if (cmp != 0) {
            return cmp;
        }
        cmp = Double.compare(this.price, other.price);
        if (cmp != 0) {
            return cmp;
        }
        return this.format.name().compareTo(other.format.name());
    }

    private static String requireNonBlank(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(message);
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return "Book{" + "uuid=" + uuid + ", title='" + title + '\'' + ", author='" + author + '\''
                + ", year=" + year + ", price=" + price
                + ", isbn='" + isbn + '\'' + ", publisher='" + publisher + '\''
                + ", genre=" + genre.getLabel() + ", format=" + format.getLabel() + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Book)) {
            return false;
        }
        Book book = (Book) o;
        return Objects.equals(uuid, book.uuid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid);
    }
}
