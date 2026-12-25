package ua.edu.sumdu.j2se.pr4;

/**
 * Похідний клас паперової книги.
 */
public class PaperBook extends Book {

    private int pages;
    private double weightGrams;

    /**
     * Створює паперову книгу з валідацією полів.
     *
     * @param title       назва книги
     * @param author      автор
     * @param year        рік видання
     * @param price       ціна
     * @param isbn        ISBN
     * @param publisher   видавництво
     * @param genre       жанр
     * @param format      формат (HARDCOVER або PAPERBACK)
     * @param pages       кількість сторінок (&gt; 0)
     * @param weightGrams вага у грамах (&gt; 0)
     */
    public PaperBook(String title, String author, int year, double price,
                     String isbn, String publisher, BookGenre genre, BookFormat format,
                     int pages, double weightGrams) {
        super(title, author, year, price, isbn, publisher, genre, format);
        setPages(pages);
        setWeightGrams(weightGrams);
    }

    /** @return кількість сторінок */
    public int getPages() { return pages; }

    /** @param pages кількість сторінок (&gt; 0) */
    public void setPages(int pages) {
        if (pages <= 0) {
            throw new IllegalArgumentException("Кількість сторінок має бути більшою за 0.");
        }
        this.pages = pages;
    }

    /** @return вага у грамах */
    public double getWeightGrams() { return weightGrams; }

    /** @param weightGrams вага у грамах (&gt; 0) */
    public void setWeightGrams(double weightGrams) {
        if (Double.isNaN(weightGrams) || Double.isInfinite(weightGrams) || weightGrams <= 0.0) {
            throw new IllegalArgumentException("Вага книги має бути більшою за 0.");
        }
        this.weightGrams = weightGrams;
    }

    @Override
    public String describe() {
        return "[PaperBook] " + getTitle() + " (" + pages + " стор., " + weightGrams + " г)";
    }

    @Override
    public String toString() {
        return "PaperBook{" + super.toString()
                + ", pages=" + pages + ", weightGrams=" + weightGrams + '}';
    }
}
