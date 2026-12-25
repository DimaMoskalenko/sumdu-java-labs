package ua.edu.sumdu.j2se.pr4;

import java.util.Objects;

/** Модель книги з валідацією, конструктором копіювання, статичним лічильником та enum. */
public class Book {

    private static final int MAX_YEAR = 2026;
    private static int createdCount = 0;

    private String title;
    private String author;
    private int year;
    private double price;
    private String isbn;
    private String publisher;
    private BookGenre genre;
    private BookFormat format;

    /** Створює об'єкт Book з перевіркою параметрів. */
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
        createdCount++;
    }

    /** Конструктор копіювання. */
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
        createdCount++;
    }

    /** @return кількість створених об'єктів Book */
    public static int getCreatedCount() {
        return createdCount;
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
