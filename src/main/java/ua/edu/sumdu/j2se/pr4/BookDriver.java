package ua.edu.sumdu.j2se.pr4;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Консольний драйвер для Практичної роботи №10 (Варіант 2) з пошуком у колекції.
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
                case "1":
                    searchMenu(scanner, books);
                    break;
                case "2":
                    createObjectMenu(scanner, books);
                    break;
                case "3":
                    printAllBooks(books);
                    break;
                case "4":
                    storage.saveToFile(INPUT_FILE, books);
                    running = false;
                    System.out.println("Роботу програми завершено.");
                    break;
                default:
                    System.out.println("Помилка: оберіть пункт 1, 2, 3 або 4.");
                    break;
            }
        }

        scanner.close();
    }

    private static void printHeader() {
        System.out.println("=======================================================");
        System.out.println("Практична робота №10 | Варіант 2 | Collection Search");
        System.out.println("Студент: Москаленко Дмитро, група ДСВ1-102");
        System.out.println("=======================================================");
    }

    private static void printMainMenu() {
        System.out.println("\n=== Головне меню ===");
        System.out.println("1. Пошук об'єкта");
        System.out.println("2. Створити новий об'єкт");
        System.out.println("3. Вивести інформацію про всі об'єкти");
        System.out.println("4. Завершити роботу програми (зберегти у input.txt)");
        System.out.print("Ваш вибір: ");
    }

    private static void searchMenu(Scanner scanner, List<Book> books) {
        while (true) {
            System.out.println("\n=== Підменю пошуку ===");
            System.out.println("1. Пошук за автором");
            System.out.println("2. Пошук за жанром");
            System.out.println("3. Пошук за діапазоном цін");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Ваш вибір: ");
            String choice = scanner.nextLine().trim();

            if ("0".equals(choice)) {
                return;
            }

            switch (choice) {
                case "1":
                    handleSearchByAuthor(scanner, books);
                    break;
                case "2":
                    handleSearchByGenre(scanner, books);
                    break;
                case "3":
                    handleSearchByPriceRange(scanner, books);
                    break;
                default:
                    System.out.println("Помилка: оберіть критерій 1..3 або 0.");
                    break;
            }
        }
    }

    private static void handleSearchByAuthor(Scanner scanner, List<Book> books) {
        String query = readNonEmptyLine(scanner, "Введіть фрагмент імені автора: ");
        List<Book> matches = findBooksByAuthor(books, query);
        printSearchResults("автор містить \"" + query + "\"", matches);
    }

    private static void handleSearchByGenre(Scanner scanner, List<Book> books) {
        BookGenre genre = readGenre(scanner);
        List<Book> matches = findBooksByGenre(books, genre);
        printSearchResults("жанр = " + genre.getLabel(), matches);
    }

    private static void handleSearchByPriceRange(Scanner scanner, List<Book> books) {
        double minPrice = readDouble(scanner, "Мінімальна ціна: ");
        double maxPrice = readDouble(scanner, "Максимальна ціна: ");
        if (minPrice > maxPrice) {
            System.out.println("Помилка: мінімальна ціна не може бути більшою за максимальну.");
            return;
        }
        List<Book> matches = findBooksByPriceRange(books, minPrice, maxPrice);
        printSearchResults("ціна в межах [" + minPrice + "; " + maxPrice + "]", matches);
    }

    /**
     * Шукає книги за фрагментом імені автора без зміни вихідної колекції.
     *
     * @param books       вихідна колекція
     * @param authorQuery пошуковий рядок
     * @return список знайдених книг
     */
    public static List<Book> findBooksByAuthor(List<Book> books, String authorQuery) {
        List<Book> result = new ArrayList<>();
        if (books == null || authorQuery == null) {
            return result;
        }
        String needle = authorQuery.trim().toLowerCase(Locale.ROOT);
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book != null && book.getAuthor().toLowerCase(Locale.ROOT).contains(needle)) {
                result.add(book);
            }
        }
        return result;
    }

    /**
     * Шукає книги за жанром без зміни вихідної колекції.
     *
     * @param books вихідна колекція
     * @param genre жанр для пошуку
     * @return список знайдених книг
     */
    public static List<Book> findBooksByGenre(List<Book> books, BookGenre genre) {
        List<Book> result = new ArrayList<>();
        if (books == null || genre == null) {
            return result;
        }
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book != null && book.getGenre() == genre) {
                result.add(book);
            }
        }
        return result;
    }

    /**
     * Шукає книги за діапазоном цін (включно) без зміни вихідної колекції.
     *
     * @param books    вихідна колекція
     * @param minPrice нижня межа ціни
     * @param maxPrice верхня межа ціни
     * @return список знайдених книг
     */
    public static List<Book> findBooksByPriceRange(List<Book> books, double minPrice, double maxPrice) {
        List<Book> result = new ArrayList<>();
        if (books == null) {
            return result;
        }
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book != null && book.getPrice() >= minPrice && book.getPrice() <= maxPrice) {
                result.add(book);
            }
        }
        return result;
    }

    private static void printSearchResults(String criteria, List<Book> matches) {
        if (matches.isEmpty()) {
            System.out.println("За критерієм (" + criteria + ") жодного об'єкта не знайдено.");
            return;
        }
        System.out.println("\n=== Результати пошуку (" + criteria + "): " + matches.size() + " ===");
        for (int i = 0; i < matches.size(); i++) {
            Book book = matches.get(i);
            System.out.println((i + 1) + ". " + book.describe());
            System.out.println("   " + book);
        }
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
            if (idx >= 0 && idx < values.length) {
                return values[idx];
            }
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
            if (idx >= 0 && idx < values.length) {
                return values[idx];
            }
            System.out.println("Помилка: оберіть номер зі списку.");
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
