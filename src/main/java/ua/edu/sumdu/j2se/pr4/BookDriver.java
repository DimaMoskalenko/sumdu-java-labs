package ua.edu.sumdu.j2se.pr4;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/** Консольний драйвер для Практичної роботи №6 (Варіант 2). */
public class BookDriver {

    public static void main(String[] args) {
        printHeader();

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        BookCatalog catalog = new BookCatalog("Каталог СумДУ — Варіант 2");
        Book first = new Book("Clean Code", "Robert C. Martin", 2008, 42.50,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK);
        Book copyOfFirst = new Book(first);
        Book second = new Book("Effective Java", "Joshua Bloch", 2018, 49.99,
                "978-0134685991", "Addison-Wesley", BookGenre.ARCHITECTURE, BookFormat.HARDCOVER);

        catalog.addBook(first);
        catalog.addBook(copyOfFirst);
        catalog.addBook(second);

        System.out.println("Перевірка копіювання (equals): " + first.equals(copyOfFirst));
        System.out.println("Створено об'єктів Book (статичний лічильник): " + Book.getCreatedCount());

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> createBookInteractive(scanner, catalog);
                case "2" -> printCatalog(catalog);
                case "3" -> {
                    running = false;
                    System.out.println("Роботу завершено.");
                }
                default -> System.out.println("Помилка: оберіть пункт меню 1, 2 або 3.");
            }
        }
        scanner.close();
    }

    private static void printHeader() {
        System.out.println("====================================================");
        System.out.println("Практична робота №6 | Варіант 2 | BookCatalog");
        System.out.println("Студент: Москаленко Дмитро, група ДСВ1-102");
        System.out.println("====================================================");
    }

    private static void printMenu() {
        System.out.println("\n=== Меню ===");
        System.out.println("1. Створити новий об'єкт");
        System.out.println("2. Вивести інформацію про всі об'єкти");
        System.out.println("3. Завершити роботу");
        System.out.print("Ваш вибір: ");
    }

    private static void createBookInteractive(Scanner scanner, BookCatalog catalog) {
        String title = readNonEmptyLine(scanner, "Назва книги: ");
        String author = readNonEmptyLine(scanner, "Автор: ");
        int year = readInt(scanner, "Рік видання: ");
        double price = readDouble(scanner, "Ціна: ");
        String isbn = readNonEmptyLine(scanner, "ISBN: ");
        String publisher = readNonEmptyLine(scanner, "Видавництво: ");
        BookGenre genre = readGenre(scanner);
        BookFormat format = readFormat(scanner);

        try {
            Book book = new Book(title, author, year, price, isbn, publisher, genre, format);
            catalog.addBook(book);
            System.out.println("Книгу додано. Усього створено Book: " + Book.getCreatedCount());
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка створення книги: " + e.getMessage());
        }
    }

    private static void printCatalog(BookCatalog catalog) {
        List<Book> books = catalog.getBooks();
        System.out.println("\n=== " + catalog.getCatalogName() + " (" + books.size() + ") ===");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
        System.out.printf(Locale.US, "Сумарна вартість: %.2f%n", catalog.calculateTotalPrice());
        System.out.println("Кількість книг (PROGRAMMING): " + catalog.countByGenre(BookGenre.PROGRAMMING));
    }

    private static BookGenre readGenre(Scanner scanner) {
        BookGenre[] values = BookGenre.values();
        while (true) {
            System.out.println("Оберіть жанр:");
            for (int i = 0; i < values.length; i++) {
                System.out.println("  " + (i + 1) + ". " + values[i].getLabel());
            }
            int idx = readInt(scanner, "Номер жанру: ") - 1;
            if (idx >= 0 && idx < values.length) return values[idx];
            System.out.println("Помилка: оберіть номер зі списку.");
        }
    }

    private static BookFormat readFormat(Scanner scanner) {
        BookFormat[] values = BookFormat.values();
        while (true) {
            System.out.println("Оберіть формат:");
            for (int i = 0; i < values.length; i++) {
                System.out.println("  " + (i + 1) + ". " + values[i].getLabel());
            }
            int idx = readInt(scanner, "Номер формату: ") - 1;
            if (idx >= 0 && idx < values.length) return values[idx];
            System.out.println("Помилка: оберіть номер зі списку.");
        }
    }

    private static String readNonEmptyLine(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.println("Помилка: рядок не може бути порожнім.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                return Integer.parseInt(raw);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть ціле число.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(raw);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть коректне число.");
            }
        }
    }
}
