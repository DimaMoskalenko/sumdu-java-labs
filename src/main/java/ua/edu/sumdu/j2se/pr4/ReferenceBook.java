package ua.edu.sumdu.j2se.pr4;

/** Похідний клас довідкового/бібліотечного видання (розширює PaperBook). */
public class ReferenceBook extends PaperBook {

    private String editionCode;
    private String librarySection;

    public ReferenceBook(String title, String author, int year, double price,
                         String isbn, String publisher, BookGenre genre, BookFormat format,
                         int pages, double weightGrams,
                         String editionCode, String librarySection) {
        super(title, author, year, price, isbn, publisher, genre, format, pages, weightGrams);
        setEditionCode(editionCode);
        setLibrarySection(librarySection);
    }

    public String getEditionCode() { return editionCode; }
    public void setEditionCode(String editionCode) {
        if (editionCode == null || editionCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Шифр видання не може бути порожнім.");
        }
        this.editionCode = editionCode.trim();
    }

    public String getLibrarySection() { return librarySection; }
    public void setLibrarySection(String librarySection) {
        if (librarySection == null || librarySection.trim().isEmpty()) {
            throw new IllegalArgumentException("Секція бібліотеки не може бути порожньою.");
        }
        this.librarySection = librarySection.trim();
    }

    @Override
    public String describe() {
        return "[ReferenceBook] " + getTitle() + " [" + editionCode + ", зал: " + librarySection + "]";
    }

    @Override
    public String toString() {
        return "ReferenceBook{" + super.toString()
                + ", editionCode='" + editionCode + '\'' + ", librarySection='" + librarySection + '\'' + '}';
    }
}
