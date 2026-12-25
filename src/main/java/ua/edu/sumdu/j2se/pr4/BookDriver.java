package ua.edu.sumdu.j2se.pr4;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Консольний драйвер для Практичної роботи №9 (Варіант 2) з роботою через input.txt.
 */
public class BookDriver {

    private static final String INPUT_FILE = "input.txt";

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        printHeader();

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        BookStorage storage = new BookStorage();
        List<Book> books = new ArrayList<>(storage.loadFromFile(INPUT_FILE));
        System.out.println("Завантажено об'єктів з " + INPUT_FILE + ": " + books.size());

        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> createObjectMenu(scanner, books);
                case "2" -> printAllBooks(books);
                case "3" -> {
                    storage.saveToFile(INPUT_FILE, books);
                    running = false;
                    System.out.println("Роботу програми завершено.");
                }
                default -> System.out.println("Помилка: оберіть пункт 1, 2 або 3.");
            }
        }

        scanner.close();
    }

    private static void printHeader() {
        System.out.println("=======================================================");
        System.out.println("Практична робота №9 | Варіант 2 | File I/O (input.txt)");
        System.out.println("Студент: Москаленко Дмитро, група ДСВ1-102");
        System.out.println("=======================================================");
    }

    private static void printMainMenu() {
        System.out.println("\n=== Головне меню ===");
        System.out.println("1. Створити новий об'єкт");
        System.out.println("2. Вивести інформацію про всі об'єкти");
        System.out.println("3. Завершити роботу програми (зберегти у input.txt)");
        System.out.print("Ваш вибір: ");
    }

    private static void createObjectMenu(Scanner scanner, List<Book> books) {
        System.out.println("\nОберіть тип об'єкта:");
        System.out.println("1. Book (базова книга)");
        System.out.println("2. EBook (електронна книга)");
        System.out.println("3. PaperBook (паперова книга)");
        System.out.println("4. AudioBook (аудіокнига)");
        System.out.println("5. ReferenceBook (довідкове видання)");
        System.out.println("0. Повернутися до головного меню");
        System.out.print("Ваш вибір: ");
        String typeChoice = scanner.nextLine().trim();

        if ("0".equals(typeChoice)) {
            System.out.println("Повернення до головного меню без створення об'єкта.");
            return;
        }

        try {
            Book created;
            switch (typeChoice) {
                case "1":
                    created = createBook(scanner);
                    break;
                case "2":
                    created = createEBook(scanner);
                    break;
                case "3":
                    created = createPaperBook(scanner);
                    break;
                case "4":
                    created = createAudioBook(scanner);
                    break;
                case "5":
                    created = createReferenceBook(scanner);
                    break;
                default:
                    System.out.println("Невірний вибір типу. Об'єкт не створено.");
                    return;
            }
            books.add(created);
            System.out.println("Об'єкт додано до колекції: " + created.describe());
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка створення об'єкта: " + e.getMessage());
        }
    }

    private static Book createBook(Scanner scanner) {
        String title = readNonEmptyLine(scanner, "Назва: ");
        String author = readNonEmptyLine(scanner, "Автор: ");
        int year = readInt(scanner, "Рік: ");
        double price = readDouble(scanner, "Ціна: ");
        String isbn = readNonEmptyLine(scanner, "ISBN: ");
        String publisher = readNonEmptyLine(scanner, "Видавництво: ");
        BookGenre genre = readGenre(scanner);
        BookFormat format = readFormat(scanner);
        return new Book(title, author, year, price, isbn, publisher, genre, format);
    }

    private static EBook createEBook(Scanner scanner) {
        String title = readNonEmptyLine(scanner, "Назва: ");
        String author = readNonEmptyLine(scanner, "Автор: ");
        int year = readInt(scanner, "Рік: ");
        double price = readDouble(scanner, "Ціна: ");
        String isbn = readNonEmptyLine(scanner, "ISBN: ");
        String publisher = readNonEmptyLine(scanner, "Видавництво: ");
        BookGenre genre = readGenre(scanner);
        double sizeMb = readDouble(scanner, "Розмір файлу (МБ): ");
        String fileFormat = readNonEmptyLine(scanner, "Формат файлу (EPUB/PDF): ");
        return new EBook(title, author, year, price, isbn, publisher, genre, sizeMb, fileFormat);
    }

    private static PaperBook createPaperBook(Scanner scanner) {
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
        return new PaperBook(title, author, year, price, isbn, publisher, genre, format, pages, weight);
    }

    private static AudioBook createAudioBook(Scanner scanner) {
        String title = readNonEmptyLine(scanner, "Назва: ");
        String author = readNonEmptyLine(scanner, "Автор: ");
        int year = readInt(scanner, "Рік: ");
        double price = readDouble(scanner, "Ціна: ");
        String isbn = readNonEmptyLine(scanner, "ISBN: ");
        String publisher = readNonEmptyLine(scanner, "Видавництво: ");
        BookGenre genre = readGenre(scanner);
        double sizeMb = readDouble(scanner, "Розмір файлу (МБ): ");
        String fileFormat = readNonEmptyLine(scanner, "Формат файлу (MP3/M4B): ");
        String narrator = readNonEmptyLine(scanner, "Читець: ");
        int duration = readInt(scanner, "Тривалість (хв): ");
        return new AudioBook(title, author, year, price, isbn, publisher, genre, sizeMb, fileFormat, narrator, duration);
    }

    private static ReferenceBook createReferenceBook(Scanner scanner) {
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
        String code = readNonEmptyLine(scanner, "Шифр видання: ");
        String section = readNonEmptyLine(scanner, "Секція бібліотеки: ");
        return new ReferenceBook(title, author, year, price, isbn, publisher, genre, format, pages, weight, code, section);
    }

    private static void printAllBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Колекція порожня.");
            return;
        }
        System.out.println("\n=== Усі об'єкти в колекції (" + books.size() + ") ===");
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            System.out.println((i + 1) + ". " + book.describe());
            System.out.println("   " + book);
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
