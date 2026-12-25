package ua.edu.sumdu.j2se.pr4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Клас агрегації для зберігання та обробки об'єктів Book. */
public class BookCatalog {

    private final String catalogName;
    private final List<Book> books;

    /** Створює каталог з непорожньою назвою. */
    public BookCatalog(String catalogName) {
        if (catalogName == null || catalogName.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва каталогу не може бути порожньою.");
        }
        this.catalogName = catalogName.trim();
        this.books = new ArrayList<>();
    }

    public String getCatalogName() { return catalogName; }

    /** Додає книгу до каталогу. */
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Неможливо додати null у каталог.");
        }
        books.add(book);
    }

    /** @return незмінюваний список книг */
    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    /** @return сумарна вартість книг */
    public double calculateTotalPrice() {
        double total = 0.0;
        for (Book book : books) {
            total += book.getPrice();
        }
        return total;
    }

    /** @return кількість книг заданого жанру */
    public int countByGenre(BookGenre genre) {
        if (genre == null) {
            throw new IllegalArgumentException("Жанр не може бути null.");
        }
        int count = 0;
        for (Book book : books) {
            if (book.getGenre() == genre) {
                count++;
            }
        }
        return count;
    }
}
