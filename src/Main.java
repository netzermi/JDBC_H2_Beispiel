import java.util.List;
import java.util.Optional;
import main.domain.Kunde;
import main.repository.H2KundeRepositoryImpl;
import main.repository.KundeRepository;



/**
 * Einfache Test-Harness zum Ausführen erster Tests der Repository-Methoden.
 *
 * Diese Tests sind keine JUnit-Tests, sondern eine kleine Main-Anwendung,
 * die verschiedene Repository-Methoden aufruft und einfache Assertions
 * durchführt. Sie nutzen die H2-Inmemory-/Datei-DB wie im Projekt konfiguriert.
 */
public class Main {

    public static void main(String[] args) {
        try {
            H2KundeRepositoryImpl repo = new H2KundeRepositoryImpl();

            System.out.println("Starte Repository-Tests...");

            testGetById(repo);
            testGetByPlz(repo);
            testUpdate(repo);
            testDelete(repo);

            System.out.println("Alle Tests beendet.");

        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) throw new AssertionError("Assertion failed: " + message);
    }

    private static void testGetById(KundeRepository repo) {
        Optional<Kunde> maybe = repo.getById(1L);
        assertTrue(maybe.isPresent(), "Erwartet Eintrag mit ID=1");
        Kunde k = maybe.get();
        System.out.println("testGetById: gefunden = " + k);
        System.out.println("testGetById: PASS");
    }

    private static void testGetByPlz(KundeRepository repo) {
        List<Kunde> list = repo.getAllByPlz("1010");
        System.out.println("testGetByPlz(1010): size=" + list.size());
        assertTrue(list.size() >= 1, "Erwartet mindestens einen Kunden mit PLZ '1010'");
        System.out.println("testGetByPlz: PASS");
    }

    private static void testUpdate(H2KundeRepositoryImpl repo) {
        // Wir nehmen einen existierenden Datensatz (ID=1) und ändern den Vornamen.
        Optional<Kunde> maybe = repo.getById(1L);
        if (!maybe.isPresent()) {
            System.out.println("testUpdate: ID=1 nicht gefunden, überspringe Update-Test");
            return;
        }
        Kunde original = maybe.get();
        String alterVorname = original.getVorname();
        String neuerVorname = alterVorname + " Updated";
        original.setVorname(neuerVorname);

        Optional<Kunde> updated = repo.update(original);
        assertTrue(updated.isPresent(), "Update sollte einen Kunden zurückgeben");
        assertTrue(updated.get().getVorname().equals(neuerVorname), "Vorname muss aktualisiert sein");

        Optional<Kunde> reloaded = repo.getById(original.getId());
        assertTrue(reloaded.isPresent(), "Reload nach Update muss vorhanden sein");
        assertTrue(reloaded.get().getVorname().equals(neuerVorname), "Reload-Vorname muss dem neuen Vornamen entsprechen");
        System.out.println("testUpdate: PASS (alter=" + alterVorname + ", neu=" + neuerVorname + ")");
    }

    private static void testDelete(H2KundeRepositoryImpl repo) {
        // Wir löschen ID=12 (sollte aus den Dummy-Daten vorhanden sein)
        long idToDelete = 12L;
        Optional<Kunde> maybe = repo.getById(idToDelete);
        if (!maybe.isPresent()) {
            System.out.println("testDelete: ID=" + idToDelete + " nicht gefunden, überspringe Delete-Test");
            return;
        }
        boolean deleted = repo.delete(idToDelete);
        assertTrue(deleted, "Delete sollte true zurückgeben");
        Optional<Kunde> after = repo.getById(idToDelete);
        assertTrue(!after.isPresent(), "Nach Delete darf der Eintrag nicht mehr vorhanden sein");
        System.out.println("testDelete: PASS (ID=" + idToDelete + ")");
    }
}

