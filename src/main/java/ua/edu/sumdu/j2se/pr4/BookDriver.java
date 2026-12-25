package ua.edu.sumdu.j2se.pr4;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Консольний драйвер для Практичної роботи №7 (Варіант 2).
 */
public class BookDriver {

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        printHeader();

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        List<Book> books = new ArrayList<>();
        books.add(new Book("Clean Code", "Robert C. Martin", 2008, 42.50,
                "978-0132350884", "Prentice Hall", BookGenre.PROGRAMMING, BookFormat.PAPERBACK));
        books.add(new EBook("Effective Java (EPUB)", "Joshua Bloch", 2018, 34.99,
                "978-0134685991", "Addison-Wesley", BookGenre.ARCHITECTURE, 12.4, "EPUB"));
        books.add(new PaperBook("Design Patterns", "Erich Gamma", 1994, 55.00,
                "978-0201633610", "Addison-Wesley", BookGenre.ARCHITECTURE, BookFormat.HARDCOVER, 395, 720.0));

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> books.add(createBaseBook(scanner));
                case "2" -> books.add(createEBook(scanner));
                case "3" -> books.add(createPaperBook(scanner));
                case "4" -> printBooksPolymorphic(books);
                case "5" -> {
                    running = false;
                    System.out.println("Роботу завершено.");
                }
                default -> System.out.println("Помилка: оберіть пункт меню 1..5.");
            }
        }

        scanner.close();
    }

    private static void printHeader() {
        System.out.println("====================================================");
        System.out.println("Практична робота №7 | Варіант 2 | ArrayList & Polymorphism");
        System.out.println("Студент: Москаленко Дмитро, група ДСВ1-102");
        System.out.println("====================================================");
    }

    private static void printMenu() {
        System.out.println("\n=== Меню ===");
        System.out.println("1. Створити базовий об'єкт Book");
        System.out.println("2. Створити електронну книгу EBook");
        System.out.println("3. Створити паперову книгу PaperBook");
        System.out.println("4. Вивести інформацію про всі об'єкти (поліморфізм)");
        System.out.println("5. Завершити роботу");
        System.out.print("Ваш вибір: ");
    }

    private static Book createBaseBook(Scanner scanner) {
        while (true) {
            String title = readNonEmptyLine(scanner, "Назва: ");
            String author = readNonEmptyLine(scanner, "Автор: ");
            int year = readInt(scanner, "Рік: ");
            double price = readDouble(scanner, "Ціна: ");
            String isbn = readNonEmptyLine(scanner, "ISBN: ");
            String publisher = readNonEmptyLine(scanner, "Видавництво: ");
            BookGenre genre = readGenre(scanner);
            BookFormat format = readFormat(scanner);

            try {
                Book book = new Book(title, author, year, price, isbn, publisher, genre, format);
                System.out.println("Додано Book.");
                return book;
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static EBook createEBook(Scanner scanner) {
        while (true) {
            String title = readNonEmptyLine(scanner, "Назва: ");
            String author = readNonEmptyLine(scanner, "Автор: ");
            int year = readInt(scanner, "Рік: ");
            double price = readDouble(scanner, "Ціна: ");
            String isbn = readNonEmptyLine(scanner, "ISBN: ");
            String publisher = readNonEmptyLine(scanner, "Видавництво: ");
            BookGenre genre = readGenre(scanner);
            double sizeMb = readDouble(scanner, "Розмір файлу (МБ): ");
            String fileFormat = readNonEmptyLine(scanner, "Формат файлу (EPUB/PDF): ");

            try {
                EBook ebook = new EBook(title, author, year, price, isbn, publisher, genre, sizeMb, fileFormat);
                System.out.println("Додано EBook.");
                return ebook;
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static PaperBook createPaperBook(Scanner scanner) {
        while (true) {
            String title = readNonEmptyLine(scanner, "Назва: ");
            String author = readNonEmptyLine(scanner, "Автор: ");
            int year = readInt(scanner, "Рік: ");
            double price = readDouble(scanner, "Ціна: ");
            String isbn = readNonEmptyLine(scanner, "ISBN: ");
            String publisher = readNonEmptyLine(scanner, "Видавництво: ");
            BookGenre genre = readGenre(scanner);
            BookFormat format = readFormat(scanner);
            int pages = readInt(scanner, "Кількість сторінок: ");
            double weight = readDouble(scanner, "Вага (г): ");

            try {
                PaperBook paper = new PaperBook(title, author, year, price, isbn, publisher, genre, format, pages, weight);
                System.out.println("Додано PaperBook.");
                return paper;
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void printBooksPolymorphic(List<Book> books) {
        System.out.println("\n=== Усі книги (" + books.size() + ") ===");
        for (int i = 0; i < books.size(); i++) {
            Book item = books.get(i);
            System.out.println((i + 1) + ". " + item.describe());
            System.out.println("   " + item);
        }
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
