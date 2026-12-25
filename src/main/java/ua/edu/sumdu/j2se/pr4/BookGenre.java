package ua.edu.sumdu.j2se.pr4;

/** Перерахування жанрів книги (ПР №6, Варіант 2). */
public enum BookGenre {
    PROGRAMMING("Програмування"),
    ARCHITECTURE("Архітектура ПЗ"),
    SCIENCE("Наука"),
    FICTION("Художня література");

    private final String label;

    BookGenre(String label) {
        this.label = label;
    }

    /** @return назва жанру українською */
    public String getLabel() {
        return label;
    }
}
