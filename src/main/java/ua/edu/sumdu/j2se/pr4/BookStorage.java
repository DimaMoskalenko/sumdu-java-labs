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
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Клас збереження та відновлення об'єктів ієрархії Book у текстовому файлі.
 */
public class BookStorage {

    /**
     * Завантажує список книг із файлу input.txt.
     *
     * @param filePath шлях до файлу
     * @return список коректно відновлених об'єктів
     */
    public List<Book> loadFromFile(String filePath) {
        List<Book> result = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("Файл " + filePath + " не знайдено. Починаємо з порожньої колекції.");
            return result;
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
                    Book book = parseBook(trimmed);
                    result.add(book);
                } catch (IllegalArgumentException e) {
                    System.out.println("Попередження: пропущено некоректний рядок #" + lineNumber + " (" + e.getMessage() + ")");
                }
            }
        } catch (IOException e) {
            System.out.println("Помилка читання файлу " + filePath + ": " + e.getMessage());
        }
        return result;
    }

    /**
     * Зберігає актуальний список книг у файл input.txt.
     *
     * @param filePath шлях до файлу
     * @param books    колекція об'єктів
     */
    public void saveToFile(String filePath, List<Book> books) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))) {
            for (Book book : books) {
                writer.write(serializeBook(book));
                writer.newLine();
            }
            System.out.println("Дані збережено у файл " + filePath + " (" + books.size() + " об'єктів).");
        } catch (IOException e) {
            System.out.println("Помилка запису у файл " + filePath + ": " + e.getMessage());
        }
    }

    private String serializeBook(Book book) {
        if (book instanceof AudioBook) {
            AudioBook audio = (AudioBook) book;
            return String.format(Locale.US,
                    "AUDIOBOOK|%s|%s|%d|%s|%s|%s|%s|%s|%s|%s|%d",
                    escape(audio.getTitle()), escape(audio.getAuthor()), audio.getYear(),
                    Double.toString(audio.getPrice()), escape(audio.getIsbn()), escape(audio.getPublisher()),
                    audio.getGenre().name(), Double.toString(audio.getFileSizeMb()), escape(audio.getFileFormat()),
                    escape(audio.getNarrator()), audio.getDurationMinutes());
        }
        if (book instanceof EBook) {
            EBook ebook = (EBook) book;
            return String.format(Locale.US,
                    "EBOOK|%s|%s|%d|%s|%s|%s|%s|%s|%s",
                    escape(ebook.getTitle()), escape(ebook.getAuthor()), ebook.getYear(),
                    Double.toString(ebook.getPrice()), escape(ebook.getIsbn()), escape(ebook.getPublisher()),
                    ebook.getGenre().name(), Double.toString(ebook.getFileSizeMb()), escape(ebook.getFileFormat()));
        }
        if (book instanceof ReferenceBook) {
            ReferenceBook ref = (ReferenceBook) book;
            return String.format(Locale.US,
                    "REFERENCEBOOK|%s|%s|%d|%s|%s|%s|%s|%s|%d|%s|%s|%s",
                    escape(ref.getTitle()), escape(ref.getAuthor()), ref.getYear(),
                    Double.toString(ref.getPrice()), escape(ref.getIsbn()), escape(ref.getPublisher()),
                    ref.getGenre().name(), ref.getFormat().name(), ref.getPages(),
                    Double.toString(ref.getWeightGrams()), escape(ref.getEditionCode()), escape(ref.getLibrarySection()));
        }
        if (book instanceof PaperBook) {
            PaperBook paper = (PaperBook) book;
            return String.format(Locale.US,
                    "PAPERBOOK|%s|%s|%d|%s|%s|%s|%s|%s|%d|%s",
                    escape(paper.getTitle()), escape(paper.getAuthor()), paper.getYear(),
                    Double.toString(paper.getPrice()), escape(paper.getIsbn()), escape(paper.getPublisher()),
                    paper.getGenre().name(), paper.getFormat().name(), paper.getPages(),
                    Double.toString(paper.getWeightGrams()));
        }
        return String.format(Locale.US,
                "BOOK|%s|%s|%d|%s|%s|%s|%s|%s",
                escape(book.getTitle()), escape(book.getAuthor()), book.getYear(),
                Double.toString(book.getPrice()), escape(book.getIsbn()), escape(book.getPublisher()),
                book.getGenre().name(), book.getFormat().name());
    }

    private Book parseBook(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 2) {
            throw new IllegalArgumentException("Недостатньо полів");
        }
        String type = parts[0].trim();
        switch (type) {
            case "BOOK":
                if (parts.length != 9) throw new IllegalArgumentException("Очікувалось 9 полів для BOOK");
                return new Book(unescape(parts[1]), unescape(parts[2]),
                        Integer.parseInt(parts[3].trim()), Double.parseDouble(parts[4].trim()),
                        unescape(parts[5]), unescape(parts[6]),
                        BookGenre.valueOf(parts[7].trim()), BookFormat.valueOf(parts[8].trim()));
            case "EBOOK":
                if (parts.length != 10) throw new IllegalArgumentException("Очікувалось 10 полів для EBOOK");
                return new EBook(unescape(parts[1]), unescape(parts[2]),
                        Integer.parseInt(parts[3].trim()), Double.parseDouble(parts[4].trim()),
                        unescape(parts[5]), unescape(parts[6]),
                        BookGenre.valueOf(parts[7].trim()),
                        Double.parseDouble(parts[8].trim()), unescape(parts[9]));
            case "PAPERBOOK":
                if (parts.length != 11) throw new IllegalArgumentException("Очікувалось 11 полів для PAPERBOOK");
                return new PaperBook(unescape(parts[1]), unescape(parts[2]),
                        Integer.parseInt(parts[3].trim()), Double.parseDouble(parts[4].trim()),
                        unescape(parts[5]), unescape(parts[6]),
                        BookGenre.valueOf(parts[7].trim()), BookFormat.valueOf(parts[8].trim()),
                        Integer.parseInt(parts[9].trim()), Double.parseDouble(parts[10].trim()));
            case "AUDIOBOOK":
                if (parts.length != 12) throw new IllegalArgumentException("Очікувалось 12 полів для AUDIOBOOK");
                return new AudioBook(unescape(parts[1]), unescape(parts[2]),
                        Integer.parseInt(parts[3].trim()), Double.parseDouble(parts[4].trim()),
                        unescape(parts[5]), unescape(parts[6]),
                        BookGenre.valueOf(parts[7].trim()),
                        Double.parseDouble(parts[8].trim()), unescape(parts[9]),
                        unescape(parts[10]), Integer.parseInt(parts[11].trim()));
            case "REFERENCEBOOK":
                if (parts.length != 13) throw new IllegalArgumentException("Очікувалось 13 полів для REFERENCEBOOK");
                return new ReferenceBook(unescape(parts[1]), unescape(parts[2]),
                        Integer.parseInt(parts[3].trim()), Double.parseDouble(parts[4].trim()),
                        unescape(parts[5]), unescape(parts[6]),
                        BookGenre.valueOf(parts[7].trim()), BookFormat.valueOf(parts[8].trim()),
                        Integer.parseInt(parts[9].trim()), Double.parseDouble(parts[10].trim()),
                        unescape(parts[11]), unescape(parts[12]));
            default:
                throw new IllegalArgumentException("Невідомий тип об'єкта: " + type);
        }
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
}
