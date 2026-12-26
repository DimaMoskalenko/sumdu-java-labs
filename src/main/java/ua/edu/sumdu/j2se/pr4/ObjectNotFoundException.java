package ua.edu.sumdu.j2se.pr4;

/**
 * Власний виняток для спроби змінити або видалити неіснуючий об'єкт у Library.
 */
public class ObjectNotFoundException extends RuntimeException {

    public ObjectNotFoundException(String message) {
        super(message);
    }
}
