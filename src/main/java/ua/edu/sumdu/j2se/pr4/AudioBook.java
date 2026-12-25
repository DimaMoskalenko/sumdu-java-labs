package ua.edu.sumdu.j2se.pr4;

/** Похідний клас аудіокниги (розширює EBook). */
public class AudioBook extends EBook {

    private String narrator;
    private int durationMinutes;

    public AudioBook(String title, String author, int year, double price,
                     String isbn, String publisher, BookGenre genre,
                     double fileSizeMb, String fileFormat,
                     String narrator, int durationMinutes) {
        super(title, author, year, price, isbn, publisher, genre, fileSizeMb, fileFormat);
        setNarrator(narrator);
        setDurationMinutes(durationMinutes);
    }

    public String getNarrator() { return narrator; }
    public void setNarrator(String narrator) {
        if (narrator == null || narrator.trim().isEmpty()) {
            throw new IllegalArgumentException("Ім'я читця не може бути порожнім.");
        }
        this.narrator = narrator.trim();
    }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Тривалість має бути більшою за 0 хвилин.");
        }
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String describe() {
        return "[AudioBook] " + getTitle() + " — " + narrator + " (" + durationMinutes + " хв)";
    }

    @Override
    public String toString() {
        return "AudioBook{" + super.toString()
                + ", narrator='" + narrator + '\'' + ", durationMinutes=" + durationMinutes + '}';
    }
}
