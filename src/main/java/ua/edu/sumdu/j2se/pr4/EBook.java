package ua.edu.sumdu.j2se.pr4;

/**
 * Похідний клас електронної книги.
 */
public class EBook extends Book {

    private double fileSizeMb;
    private String fileFormat;

    /**
     * Створює електронну книгу з валідацією полів.
     *
     * @param title      назва книги
     * @param author     автор
     * @param year       рік видання
     * @param price      ціна
     * @param isbn       ISBN
     * @param publisher  видавництво
     * @param genre      жанр
     * @param fileSizeMb розмір файлу в МБ (&gt; 0)
     * @param fileFormat формат файлу (наприклад, EPUB, PDF)
     */
    public EBook(String title, String author, int year, double price,
                 String isbn, String publisher, BookGenre genre,
                 double fileSizeMb, String fileFormat) {
        super(title, author, year, price, isbn, publisher, genre, BookFormat.EBOOK);
        setFileSizeMb(fileSizeMb);
        setFileFormat(fileFormat);
    }

    /** @return розмір файлу в МБ */
    public double getFileSizeMb() { return fileSizeMb; }

    /** @param fileSizeMb розмір файлу в МБ (&gt; 0) */
    public void setFileSizeMb(double fileSizeMb) {
        if (Double.isNaN(fileSizeMb) || Double.isInfinite(fileSizeMb) || fileSizeMb <= 0.0) {
            throw new IllegalArgumentException("Розмір файлу має бути більшим за 0.");
        }
        this.fileSizeMb = fileSizeMb;
    }

    /** @return формат файлу */
    public String getFileFormat() { return fileFormat; }

    /** @param fileFormat непорожній формат файлу */
    public void setFileFormat(String fileFormat) {
        if (fileFormat == null || fileFormat.trim().isEmpty()) {
            throw new IllegalArgumentException("Формат файлу не може бути порожнім.");
        }
        this.fileFormat = fileFormat.trim().toUpperCase();
    }

    @Override
    public String describe() {
        return "[EBook] " + getTitle() + " (" + fileFormat + ", " + fileSizeMb + " MB)";
    }

    @Override
    public String toString() {
        return "EBook{" + super.toString()
                + ", fileSizeMb=" + fileSizeMb + ", fileFormat='" + fileFormat + '\'' + '}';
    }
}
