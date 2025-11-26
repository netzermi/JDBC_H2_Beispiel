package main.repository;

import java.util.Optional;

/**
 * Generische Repository-Schnittstelle für CRUD-ähnliche Operationen.
 *
 * @param <T> Typ der Entität
 * @param <I> Typ des Identifiers (z.B. Long)
 */
public interface Repository<T, I> {

    /**
     * Aktualisiert eine vorhandene Entität im Repository.
     *
     * @param entity die zu aktualisierende Entität (muss eine gültige ID enthalten)
     * @return Optional mit der aktualisierten Entität oder Optional.empty() wenn die Entität nicht gefunden oder ein Fehler aufgetreten ist
     */
    Optional<T> update(T entity);

    /**
     * Löscht eine Entität anhand ihrer ID.
     *
     * @param id Identifier der zu löschenden Entität
     * @return true wenn die Entität erfolgreich gelöscht wurde, false sonst
     */
    boolean delete(I id);

    /**
     * Liefert eine Entität anhand ihrer ID, falls vorhanden.
     *
     * @param id Identifier der Entität
     * @return Optional mit der gefundenen Entität oder Optional.empty()
     */
    Optional<T> getById(I id);

}
