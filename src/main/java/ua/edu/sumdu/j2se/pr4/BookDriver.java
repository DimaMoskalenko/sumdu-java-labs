package ua.edu.sumdu.j2se.pr4;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Консольний драйвер для Практичної роботи №5 (Варіант 2) з меню та обробкою винятків.
 */
public class BookDriver {

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        List<Book> books = new ArrayList<>();
        books.add(new Book("Clean Code", "Robert C. Martin", 2008, 42.50, "978-0132350884", "Prentice Hall"));
        books.add(new Book("Effective Java", "Joshua Bloch", 2018, 49.99, "978-0134685991", "Addison-Wesley"));

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> createBookInteractive(scanner, books);
                case "2" -> printBooks(books);
                case "3" -> {
                    running = false;
                    System.out.println("Роботу завершено.");
                }
                default -> System.out.println("Помилка: оберіть пункт меню 1, 2 або 3.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Меню BookDriver ===");
        System.out.println("1. Створити новий об'єкт");
        System.out.println("2. Вивести інформацію про всі об'єкти");
        System.out.println("3. Завершити роботу");
        System.out.print("Ваш вибір: ");
    }

    private static void createBookInteractive(Scanner scanner, List<Book> books) {
        String title = readNonEmptyLine(scanner, "Назва книги: ");
        String author = readNonEmptyLine(scanner, "Автор: ");
        int year = readInt(scanner, "Рік видання: ");
        double price = readDouble(scanner, "Ціна: ");
        String isbn = readNonEmptyLine(scanner, "ISBN: ");
        String publisher = readNonEmptyLine(scanner, "Видавництво: ");

        try {
            Book book = new Book(title, author, year, price, isbn, publisher);
            books.add(book);
            System.out.println("Книгу успішно додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка створення книги: " + e.getMessage());
        }
    }

    private static void printBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Список книг порожній.");
            return;
        }
        System.out.println("\n=== Усі книги (" + books.size() + ") ===");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }

    private static String readNonEmptyLine(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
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
