package ua.edu.sumdu.j2se.pr4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;

/**
 * Клас читання та запису фонду Library у файл input.txt.
 */
public class BookStorage {

    /**
     * Завантажує об'єкти з input.txt у Library через addNewBook.
     *
     * @param filePath шлях до файлу
     * @param library  цільовий контейнер бібліотеки
     */
    public void loadIntoLibrary(String filePath, Library library) {
        if (library == null) {
            throw new IllegalArgumentException("Library не може бути null.");
        }
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("Файл " + filePath + " не знайдено. Фонд порожній.");
            return;
        }

        int lineNumber = 0;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                try {
                    ParsedEntry entry = parseEntry(trimmed);
                    library.addNewBook(entry.book, entry.quantity);
                } catch (IllegalArgumentException e) {
                    System.out.println("Попередження: пропущено рядок #" + lineNumber + " (" + e.getMessage() + ")");
                }
            }
        } catch (IOException e) {
            System.out.println("Помилка читання файлу " + filePath + ": " + e.getMessage());
        }
    }

    /**
     * Зберігає актуальний фонд Library у файл input.txt.
     *
     * @param filePath шлях до файлу
     * @param library  контейнер бібліотеки
     */
    public void saveLibrary(String filePath, Library library) {
        if (library == null) {
            throw new IllegalArgumentException("Library не може бути null.");
        }
        List<BookItem> items = library.getItems();
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))) {
            for (int i = 0; i < items.size(); i++) {
                BookItem item = items.get(i);
                writer.write(serializeItem(item));
                writer.newLine();
            }
            System.out.println("Збережено у " + filePath + ": позицій " + items.size()
                    + ", примірників " + library.getTotalCopies() + ".");
        } catch (IOException e) {
            System.out.println("Помилка запису у файл " + filePath + ": " + e.getMessage());
        }
    }

    private String serializeItem(BookItem item) {
        Book book = item.getBook();
        int qty = item.getQuantity().intValue();
        if (book instanceof AudioBook) {
            AudioBook audio = (AudioBook) book;
            return String.format(Locale.US,
                    "AUDIOBOOK|%s|%s|%d|%s|%s|%s|%s|%s|%s|%s|%d|%d",
                    escape(audio.getTitle()), escape(audio.getAuthor()), audio.getYear(),
                    Double.toString(audio.getPrice()), escape(audio.getIsbn()), escape(audio.getPublisher()),
                    audio.getGenre().name(), Double.toString(audio.getFileSizeMb()), escape(audio.getFileFormat()),
                    escape(audio.getNarrator()), audio.getDurationMinutes(), qty);
        }
        if (book instanceof EBook) {
            EBook ebook = (EBook) book;
            return String.format(Locale.US,
                    "EBOOK|%s|%s|%d|%s|%s|%s|%s|%s|%s|%d",
                    escape(ebook.getTitle()), escape(ebook.getAuthor()), ebook.getYear(),
                    Double.toString(ebook.getPrice()), escape(ebook.getIsbn()), escape(ebook.getPublisher()),
                    ebook.getGenre().name(), Double.toString(ebook.getFileSizeMb()), escape(ebook.getFileFormat()), qty);
        }
        if (book instanceof ReferenceBook) {
            ReferenceBook ref = (ReferenceBook) book;
            return String.format(Locale.US,
                    "REFERENCEBOOK|%s|%s|%d|%s|%s|%s|%s|%s|%d|%s|%s|%s|%d",
                    escape(ref.getTitle()), escape(ref.getAuthor()), ref.getYear(),
                    Double.toString(ref.getPrice()), escape(ref.getIsbn()), escape(ref.getPublisher()),
                    ref.getGenre().name(), ref.getFormat().name(), ref.getPages(),
                    Double.toString(ref.getWeightGrams()), escape(ref.getEditionCode()), escape(ref.getLibrarySection()), qty);
        }
        if (book instanceof PaperBook) {
            PaperBook paper = (PaperBook) book;
            return String.format(Locale.US,
                    "PAPERBOOK|%s|%s|%d|%s|%s|%s|%s|%s|%d|%s|%d",
                    escape(paper.getTitle()), escape(paper.getAuthor()), paper.getYear(),
                    Double.toString(paper.getPrice()), escape(paper.getIsbn()), escape(paper.getPublisher()),
                    paper.getGenre().name(), paper.getFormat().name(), paper.getPages(),
                    Double.toString(paper.getWeightGrams()), qty);
        }
        return String.format(Locale.US,
                "BOOK|%s|%s|%d|%s|%s|%s|%s|%s|%d",
                escape(book.getTitle()), escape(book.getAuthor()), book.getYear(),
                Double.toString(book.getPrice()), escape(book.getIsbn()), escape(book.getPublisher()),
                book.getGenre().name(), book.getFormat().name(), qty);
    }

    private ParsedEntry parseEntry(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 2) {
            throw new IllegalArgumentException("Недостатньо полів");
        }
        String type = parts[0].trim();
        int qty = 1;
        Book book;

        switch (type) {
            case "BOOK":
                if (parts.length == 10) {
                    qty = Integer.parseInt(parts[9].trim());
                } else if (parts.length != 9) {
                    throw new IllegalArgumentException("Невірна кількість полів для BOOK");
                }
                book = new ConcreteBook(unescape(parts[1]), unescape(parts[2]),
                        Integer.parseInt(parts[3].trim()), Double.parseDouble(parts[4].trim()),
                        unescape(parts[5]), unescape(parts[6]),
                        BookGenre.valueOf(parts[7].trim()), BookFormat.valueOf(parts[8].trim()));
                break;
            case "EBOOK":
                if (parts.length == 11) {
                    qty = Integer.parseInt(parts[10].trim());
                } else if (parts.length != 10) {
                    throw new IllegalArgumentException("Невірна кількість полів для EBOOK");
                }
                book = new EBook(unescape(parts[1]), unescape(parts[2]),
                        Integer.parseInt(parts[3].trim()), Double.parseDouble(parts[4].trim()),
                        unescape(parts[5]), unescape(parts[6]),
                        BookGenre.valueOf(parts[7].trim()),
                        Double.parseDouble(parts[8].trim()), unescape(parts[9]));
                break;
            case "PAPERBOOK":
                if (parts.length == 12) {
                    qty = Integer.parseInt(parts[11].trim());
                } else if (parts.length != 11) {
                    throw new IllegalArgumentException("Невірна кількість полів для PAPERBOOK");
                }
                book = new PaperBook(unescape(parts[1]), unescape(parts[2]),
                        Integer.parseInt(parts[3].trim()), Double.parseDouble(parts[4].trim()),
                        unescape(parts[5]), unescape(parts[6]),
                        BookGenre.valueOf(parts[7].trim()), BookFormat.valueOf(parts[8].trim()),
                        Integer.parseInt(parts[9].trim()), Double.parseDouble(parts[10].trim()));
                break;
            case "AUDIOBOOK":
                if (parts.length == 13) {
                    qty = Integer.parseInt(parts[12].trim());
                } else if (parts.length != 12) {
                    throw new IllegalArgumentException("Невірна кількість полів для AUDIOBOOK");
                }
                book = new AudioBook(unescape(parts[1]), unescape(parts[2]),
                        Integer.parseInt(parts[3].trim()), Double.parseDouble(parts[4].trim()),
                        unescape(parts[5]), unescape(parts[6]),
                        BookGenre.valueOf(parts[7].trim()),
                        Double.parseDouble(parts[8].trim()), unescape(parts[9]),
                        unescape(parts[10]), Integer.parseInt(parts[11].trim()));
                break;
            case "REFERENCEBOOK":
                if (parts.length == 14) {
                    qty = Integer.parseInt(parts[13].trim());
                } else if (parts.length != 13) {
                    throw new IllegalArgumentException("Невірна кількість полів для REFERENCEBOOK");
                }
                book = new ReferenceBook(unescape(parts[1]), unescape(parts[2]),
                        Integer.parseInt(parts[3].trim()), Double.parseDouble(parts[4].trim()),
                        unescape(parts[5]), unescape(parts[6]),
                        BookGenre.valueOf(parts[7].trim()), BookFormat.valueOf(parts[8].trim()),
                        Integer.parseInt(parts[9].trim()), Double.parseDouble(parts[10].trim()),
                        unescape(parts[11]), unescape(parts[12]));
                break;
            default:
                throw new IllegalArgumentException("Невідомий тип: " + type);
        }
        return new ParsedEntry(book, qty);
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace("|", "\\|");
    }

    private String unescape(String value) {
        StringBuilder sb = new StringBuilder();
        boolean escaping = false;
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (escaping) {
                sb.append(c);
                escaping = false;
            } else if (c == '\\') {
                escaping = true;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private static final class ParsedEntry {
        private final Book book;
        private final int quantity;

        private ParsedEntry(Book book, int quantity) {
            this.book = book;
            this.quantity = quantity;
        }
    }
}
