package ua.edu.sumdu.j2se.pr4;

import java.util.UUID;

/**
 * Контракт для об'єктів, які мають стабільний унікальний ідентифікатор UUID.
 */
public interface Identifiable {

    /**
     * Повертає унікальний ідентифікатор об'єкта.
     *
     * @return UUID об'єкта
     */
    UUID getUuid();
}
