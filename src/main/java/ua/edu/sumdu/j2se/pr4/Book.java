package ua.edu.sumdu.j2se.pr4;

import java.util.Objects;

/**
 * Розширена модель книги для Практичної роботи №5 (Варіант 2).
 */
public class Book {

    private String title;
    private String author;
    private int year;
    private double price;
    private String isbn;
    private String publisher;

    /**
     * Конструктор з параметрами для створення об'єкта Book.
     *
     * @param title     назва книги
     * @param author    автор книги
     * @param year      рік видання
     * @param price     ціна книги
     * @param isbn      ISBN книги
     * @param publisher видавництво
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

    /** @param title назва книги */
    public void setTitle(String title) { this.title = title; }

    /** @return автор книги */
    public String getAuthor() { return author; }

    /** @param author автор книги */
    public void setAuthor(String author) { this.author = author; }

    /** @return рік видання */
    public int getYear() { return year; }

    /** @param year рік видання */
    public void setYear(int year) { this.year = year; }

    /** @return ціна книги */
    public double getPrice() { return price; }

    /** @param price ціна книги */
    public void setPrice(double price) { this.price = price; }

    /** @return ISBN книги */
    public String getIsbn() { return isbn; }

    /** @param isbn ISBN книги */
    public void setIsbn(String isbn) { this.isbn = isbn; }

    /** @return видавництво */
    public String getPublisher() { return publisher; }

    /** @param publisher видавництво */
    public void setPublisher(String publisher) { this.publisher = publisher; }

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
