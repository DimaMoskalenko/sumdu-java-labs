package ua.edu.sumdu.j2se.pr4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Клас-контейнер бібліотеки, який агрегує колекцію ArrayList з обгортками BookItem.
 */
public class Library {

    private final String name;
    private final List<BookItem> items;

    public Library(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва бібліотеки не може бути порожньою.");
        }
        this.name = name.trim();
        this.items = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addNewBook(Book bk, int quantity) {
        if (bk == null) {
            throw new IllegalArgumentException("Книга не може бути null.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Кількість має бути більшою за 0.");
        }

        for (int i = 0; i < items.size(); i++) {
            BookItem current = items.get(i);
            if (current.getBook().equals(bk)) {
                current.addQuantity(quantity);
                return;
            }
        }
        items.add(new BookItem(bk, quantity));
    }

    public List<BookItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public List<BookItem> getSortedItems() {
        Comparator<BookItem> byTitleComparator = (first, second) -> {
            int nullCmp = compareNulls(first, second);
            if (nullCmp != 0) {
                return nullCmp;
            }
            return first.getBook().compareTo(second.getBook());
        };
        return sortCopy(byTitleComparator);
    }

    public List<BookItem> getSortedByPriceAsc() {
        Comparator<BookItem> byPriceComparator = (first, second) -> {
            int nullCmp = compareNulls(first, second);
            if (nullCmp != 0) {
                return nullCmp;
            }
            Book b1 = first.getBook();
            Book b2 = second.getBook();
            int cmp = Double.compare(b1.getPrice(), b2.getPrice());
            if (cmp != 0) {
                return cmp;
            }
            return b1.compareTo(b2);
        };
        return sortCopy(byPriceComparator);
    }

    public List<BookItem> getSortedByYearDesc() {
        Comparator<BookItem> byYearDescComparator = (first, second) -> {
            int nullCmp = compareNulls(first, second);
            if (nullCmp != 0) {
                return nullCmp;
            }
            Book b1 = first.getBook();
            Book b2 = second.getBook();
            int cmp = Integer.compare(b2.getYear(), b1.getYear());
            if (cmp != 0) {
                return cmp;
            }
            return b1.compareTo(b2);
        };
        return sortCopy(byYearDescComparator);
    }

    private List<BookItem> sortCopy(Comparator<BookItem> comparator) {
        List<BookItem> sorted = new ArrayList<>(items);
        Collections.sort(sorted, comparator);
        return sorted;
    }

    private static int compareNulls(BookItem first, BookItem second) {
        if (first == second) {
            return 0;
        }
        if (first == null) {
            return -1;
        }
        if (second == null) {
            return 1;
        }
        return 0;
    }

    public int getTotalCopies() {
        int total = 0;
        for (int i = 0; i < items.size(); i++) {
            total += items.get(i).getQuantity().intValue();
        }
        return total;
    }

    public List<BookItem> findBooksByAuthor(String authorQuery) {
        List<BookItem> result = new ArrayList<>();
        if (authorQuery == null) {
            return result;
        }
        String needle = authorQuery.trim().toLowerCase(Locale.ROOT);
        for (int i = 0; i < items.size(); i++) {
            BookItem item = items.get(i);
            if (item.getBook().getAuthor().toLowerCase(Locale.ROOT).contains(needle)) {
                result.add(item);
            }
        }
        return result;
    }

    public List<BookItem> findBooksByGenre(BookGenre genre) {
        List<BookItem> result = new ArrayList<>();
        if (genre == null) {
            return result;
        }
        for (int i = 0; i < items.size(); i++) {
            BookItem item = items.get(i);
            if (item.getBook().getGenre() == genre) {
                result.add(item);
            }
        }
        return result;
    }

    /**
     * Пошук книги за строковим представленням UUID.
     *
     * @param uuidText рядок UUID
     * @return знайдений BookItem або null, якщо не знайдено
     * @throws IllegalArgumentException якщо формат UUID некоректний
     */
    public BookItem findBookByUuid(String uuidText) {
        if (uuidText == null || uuidText.trim().isEmpty()) {
            throw new IllegalArgumentException("UUID не може бути порожнім.");
        }
        java.util.UUID parsed = java.util.UUID.fromString(uuidText.trim());
        for (int i = 0; i < items.size(); i++) {
            BookItem item = items.get(i);
            if (parsed.equals(item.getBook().getUuid())) {
                return item;
            }
        }
        return null;
    }

    public List<BookItem> findBooksByPriceRange(double minPrice, double maxPrice) {
        List<BookItem> result = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            BookItem item = items.get(i);
            double price = item.getBook().getPrice();
            if (price >= minPrice && price <= maxPrice) {
                result.add(item);
            }
        }
        return result;
    }
}
