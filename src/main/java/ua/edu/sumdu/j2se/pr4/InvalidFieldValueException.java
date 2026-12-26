package ua.edu.sumdu.j2se.pr4;

/**
 * Власний виняток для некоректних значень полів об'єкта Book.
 */
public class InvalidFieldValueException extends RuntimeException {

    public InvalidFieldValueException(String message) {
        super(message);
    }
}
