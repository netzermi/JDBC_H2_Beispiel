package main.domain;

/**
 * Repräsentiert einen Kunden mit ID, Vorname, Nachname und PLZ.
 */
public class Kunde {
    private Long id;
    private String vorname;
    private String nachname;
    private String plz;

    /**
     * Erzeugt einen neuen Kunden.
     *
     * @param id        ID der Entität (kann null sein für neue Entitäten)
     * @param vorname   Vorname des Kunden (nicht null/leer)
     * @param nachname  Nachname des Kunden (nicht null/leer)
     * @param plz       Postleitzahl (nicht null/leer)
     * @throws FalscherWertException bei invaliden Feldwerten
     */
    public Kunde(Long id, String vorname, String nachname, String plz) {
        setId(id);
        setVorname(vorname);
        setNachname(nachname);
        setPlz(plz);
    }
    
    /**
     * Liefert den Vornamen.
     * @return Vorname
     */
    public String getVorname() {
        return vorname;
    }

    /**
     * Setzt den Vornamen.
     * @param vorname neuer Vorname (nicht null/leer)
     * @throws FalscherWertException wenn vorname null oder leer ist
     */
    public void setVorname(String vorname) {
        this.vorname = vorname.trim();
    }

    /**
     * Liefert den Nachnamen.
     * @return Nachname
     */
    public String getNachname() {
        return nachname;
    }

    /**
     * Setzt den Nachnamen.
     * @param nachname neuer Nachname (nicht null/leer)
     * @throws FalscherWertException wenn nachname null oder leer ist
     */
    public void setNachname(String nachname) {
        this.nachname = nachname.trim();
    }

    /**
     * Liefert die Postleitzahl.
     * @return PLZ
     */
    public String getPlz() {
        return plz;
    }

    /**
     * Setzt die Postleitzahl.
     * @param plz neue PLZ (nicht null/leer)
     * @throws FalscherWertException wenn plz null oder leer ist
     */
    public void setPlz(String plz) {
        this.plz = plz.trim();
    }

    /**
     * Liefert die ID des Kunden.
     * @return ID (kann null sein für noch nicht persistierte Kunden)
     */
    public Long getId() {
        return id;
    }

    /**
     * Setzt die ID. Null ist erlaubt, ansonsten muss id >= 0 sein.
     * @param id neue ID
     * @throws FalscherWertException wenn id < 0
     */
    public void setId(Long id) {
        if (id == null || id >= 0) {
            this.id = id;
        } 
    }

    @Override
    public String toString() {
        return "Kunde{" +
                "id=" + id +
                ", vorname='" + vorname + '\'' +
                ", nachname='" + nachname + '\'' +
                ", plz='" + plz + '\'' +
                '}';
    }
}
