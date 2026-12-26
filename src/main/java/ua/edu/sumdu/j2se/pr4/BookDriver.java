package ua.edu.sumdu.j2se.pr4;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Консольний драйвер для Практичної роботи №14 (Варіант 2) з Comparator через анонімні класи.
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

        Library library = new Library("Бібліотека СумДУ — Варіант 2");
        BookStorage storage = new BookStorage();
        storage.loadIntoLibrary(INPUT_FILE, library);
        System.out.println("Завантажено позицій: " + library.getItems().size()
                + ", усього примірників: " + library.getTotalCopies());

        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    searchMenu(scanner, library);
                    break;
                case "2":
                    createObjectMenu(scanner, library);
                    break;
                case "3":
                    printLibrary(library);
                    break;
                case "4":
                    sortMenu(scanner, library);
                    break;
                case "5":
                    storage.saveLibrary(INPUT_FILE, library);
                    running = false;
                    System.out.println("Роботу програми завершено.");
                    break;
                default:
                    System.out.println("Помилка: оберіть пункт 1, 2, 3, 4 або 5.");
                    break;
            }
        }

        scanner.close();
    }

    private static void printHeader() {
        System.out.println("=======================================================");
        System.out.println("Практична робота №14 | Варіант 2 | Comparator Inner");
        System.out.println("Студент: Москаленко Дмитро, група ДСВ1-102");
        System.out.println("=======================================================");
    }

    private static void printMainMenu() {
        System.out.println("\n=== Головне меню ===");
        System.out.println("1. Пошук об'єкта");
        System.out.println("2. Створити / додати об'єкт до бібліотеки");
        System.out.println("3. Вивести інформацію про всі об'єкти");
        System.out.println("4. Вивести відсортовану інформацію про всі книги");
        System.out.println("5. Завершити роботу програми (зберегти у input.txt)");
        System.out.print("Ваш вибір: ");
    }

    private static void sortMenu(Scanner scanner, Library library) {
        if (library.getItems().isEmpty()) {
            System.out.println("Бібліотека порожня. Сортувати нічого.");
            return;
        }

        while (true) {
            System.out.println("\nОберіть критерій сортування:");
            System.out.println("1. Сортувати за назвою (А–Я)");
            System.out.println("2. Сортувати за ціною (від дешевших до дорожчих)");
            System.out.println("3. Сортувати за роком видання (від новіших до старіших)");
            System.out.println("0. Повернутися в головне меню");
            System.out.print("Ваш вибір: ");
            String choice = scanner.nextLine().trim();

            if ("0".equals(choice)) {
                return;
            }

            switch (choice) {
                case "1":
                    printSortedList("за назвою (А–Я)", library.getSortedItems());
                    break;
                case "2":
                    printSortedList("за ціною (зростання)", library.getSortedByPriceAsc());
                    break;
                case "3":
                    printSortedList("за роком видання (спадання)", library.getSortedByYearDesc());
                    break;
                default:
                    System.out.println("Помилка: оберіть критерій 1..3 або 0.");
                    break;
            }
        }
    }

    private static void printSortedList(String criteria, List<BookItem> sorted) {
        System.out.println("\n=== Відсортований список (" + criteria + "): " + sorted.size() + " ===");
        for (int i = 0; i < sorted.size(); i++) {
            System.out.println((i + 1) + ". " + sorted.get(i));
        }
    }

    private static void searchMenu(Scanner scanner, Library library) {
        while (true) {
            System.out.println("\n=== Підменю пошуку ===");
            System.out.println("1. Пошук за автором");
            System.out.println("2. Пошук за жанром");
            System.out.println("3. Пошук за діапазоном цін");
            System.out.println("4. Пошук за UUID");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Ваш вибір: ");
            String choice = scanner.nextLine().trim();

            if ("0".equals(choice)) {
                return;
            }

            switch (choice) {
                case "1":
                    String author = readNonEmptyLine(scanner, "Введіть фрагмент імені автора: ");
                    printSearchResults("автор містить \"" + author + "\"", library.findBooksByAuthor(author));
                    break;
                case "2":
                    BookGenre genre = readGenre(scanner);
                    printSearchResults("жанр = " + genre.getLabel(), library.findBooksByGenre(genre));
                    break;
                case "3":
                    double minPrice = readDouble(scanner, "Мінімальна ціна: ");
                    double maxPrice = readDouble(scanner, "Максимальна ціна: ");
                    if (minPrice > maxPrice) {
                        System.out.println("Помилка: мінімальна ціна не може бути більшою за максимальну.");
                        break;
                    }
                    printSearchResults("ціна [" + minPrice + "; " + maxPrice + "]",
                            library.findBooksByPriceRange(minPrice, maxPrice));
                    break;
                case "4":
                    String uuidInput = readNonEmptyLine(scanner, "Введіть UUID: ");
                    try {
                        BookItem found = library.findBookByUuid(uuidInput);
                        if (found == null) {
                            System.out.println("Книгу з таким UUID не знайдено.");
                        } else {
                            System.out.println("Знайдено: " + found);
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Помилка: некоректний формат UUID.");
                    }
                    break;
                default:
                    System.out.println("Помилка: оберіть 1..4 або 0.");
                    break;
            }
        }
    }

    private static void printSearchResults(String criteria, List<BookItem> matches) {
        if (matches.isEmpty()) {
            System.out.println("За критерієм (" + criteria + ") нічого не знайдено.");
            return;
        }
        System.out.println("\n=== Результати пошуку (" + criteria + "): " + matches.size() + " ===");
        for (int i = 0; i < matches.size(); i++) {
            System.out.println((i + 1) + ". " + matches.get(i));
        }
    }

    private static void createObjectMenu(Scanner scanner, Library library) {
        System.out.println("\nОберіть тип об'єкта:");
        System.out.println("1. Book (базова книга)");
        System.out.println("2. EBook");
        System.out.println("3. PaperBook");
        System.out.println("4. AudioBook");
        System.out.println("5. ReferenceBook");
        System.out.println("0. Повернутися до головного меню");
        System.out.print("Ваш вибір: ");
        String typeChoice = scanner.nextLine().trim();

        if ("0".equals(typeChoice)) {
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
                    System.out.println("Невірний вибір типу.");
                    return;
            }
            int quantity = readInt(scanner, "Кількість примірників: ");
            library.addNewBook(created, quantity);
            System.out.println("Оновлено фонд. Усього примірників: " + library.getTotalCopies());
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void printLibrary(Library library) {
        List<BookItem> items = library.getItems();
        if (items.isEmpty()) {
            System.out.println("Бібліотека порожня.");
            return;
        }
        System.out.println("\n=== " + library.getName() + " (позицій: " + items.size()
                + ", примірників: " + library.getTotalCopies() + ") ===");
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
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
        return new ConcreteBook(title, author, year, price, isbn, publisher, genre, format);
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
