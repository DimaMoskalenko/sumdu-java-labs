package ua.edu.sumdu.j2se.pr4;

import java.util.Locale;
import java.util.Scanner;

public class BookDriver {

    private static final int BOOK_COUNT = 5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        Book[] books = new Book[BOOK_COUNT];
        books[0] = new Book("Clean Code", "Robert C. Martin", 2008, 42.50);
        books[1] = new Book("Effective Java", "Joshua Bloch", 2018, 49.99);
        books[2] = new Book("Java: A Beginner's Guide", "Herbert Schildt", 2022, 35.00);

        for (int i = 3; i < BOOK_COUNT; i++) {
            System.out.print("Назва книги #" + (i + 1) + ": ");
            String title = scanner.nextLine().trim();
            if (title.isEmpty()) title = "Untitled #" + (i + 1);

            System.out.print("Автор книги #" + (i + 1) + ": ");
            String author = scanner.nextLine().trim();
            if (author.isEmpty()) author = "Unknown";

            int year = readPositiveInt(scanner, "Рік видання: ");
            double price = readNonNegativeDouble(scanner, "Ціна: ");

            books[i] = new Book(title, author, year, price);
        }

        System.out.println("\n=== 5 книг ===");
        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " + books[i]);
        }

        System.out.println("equals тест: "
                + books[0].equals(new Book("Clean Code", "Robert C. Martin", 2008, 42.50)));
        scanner.close();
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int v = scanner.nextInt();
                scanner.nextLine();
                if (v > 0) return v;
            } else {
                scanner.nextLine();
            }
            System.out.println("Помилка: введіть додатне ціле число.");
        }
    }

    private static double readNonNegativeDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double v = scanner.nextDouble();
                scanner.nextLine();
                if (v >= 0.0) return v;
            } else {
                scanner.nextLine();
            }
            System.out.println("Помилка: введіть число >= 0.");
        }
    }
}
