package main.repository;

import java.util.List;
import main.domain.Kunde;

/**
 * Spezifische Repository-Schnittstelle für die Entität {@link main.domain.Kunde}.
 */
public interface KundeRepository extends Repository<Kunde, Long> {
    /**
     * Liefert alle Kunden mit der angegebenen PLZ.
     *
     * @param plz Postleitzahl
     * @return Liste der passenden Kunden (leer, falls keine vorhanden)
     */
    public List<Kunde> getAllByPlz(String plz);
}
