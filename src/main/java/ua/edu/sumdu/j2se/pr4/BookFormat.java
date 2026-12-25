package ua.edu.sumdu.j2se.pr4;

/** Перерахування форматів видання книги. */
public enum BookFormat {
    HARDCOVER("Тверда палітурка"),
    PAPERBACK("М'яка палітурка"),
    EBOOK("Електронна книга");

    private final String label;

    BookFormat(String label) {
        this.label = label;
    }

    /** @return назва формату українською */
    public String getLabel() {
        return label;
    }
}
