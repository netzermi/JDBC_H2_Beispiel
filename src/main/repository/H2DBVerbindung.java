package main.repository;

import java.sql.*;

/**
 * Utility-Klasse zur Verwaltung der H2-Datenbankverbindung und Initialisierung
 * von Schema und Testdaten.
 *
 * <p>Die Klasse stellt eine Singleton-Connection bereit und legt beim ersten
 * Zugriff die Tabelle sowie Beispiel-Insert-Daten an.</p>
 */
public class H2DBVerbindung {

    private static final String CONNECTION_URL = "jdbc:h2:~/test";
    private static final String USER = "sa";
    private static final String PWD = "";

    private static Connection con = null;

    private H2DBVerbindung() {
    }

    /**
     * Liefert die Singleton-Datenbankverbindung. Beim ersten Aufruf wird der
     * JDBC-Treiber geladen und die Initialisierung (Schema + Dummy-Daten)
     * durchgeführt.
     *
     * @return die JDBC-Connection zur H2-Datenbank
     * @throws ClassNotFoundException wenn der H2-Treiber nicht im Klassenpfad ist
     * @throws SQLException wenn beim Aufbau der Connection oder der Initialisierung ein Fehler auftritt
     */
    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        if (con == null) {
            Class.forName("org.h2.Driver");
            con = DriverManager.getConnection(CONNECTION_URL, USER, PWD);
            initSQL();
        }
        return con;
    }

    /**
     * Initialisiert die Datenbank: Erzeugt die Tabelle `kunde` und
     * fügt mehrere Dummy-Datensätze ein. Die Methode verwendet einfache SQL-
     * Statements und wirft SQLExceptions an den Aufrufer weiter.
     *
     * @throws SQLException bei SQL-Fehlern
     */
    private static void initSQL() throws SQLException {
        Statement stmt = con.createStatement();

        stmt.execute("DROP TABLE IF EXISTS kunde;");

        stmt.execute("CREATE TABLE IF NOT EXISTS kunde (\n" +
                "  id BIGINT AUTO_INCREMENT PRIMARY KEY,\n" +
                "  vorname VARCHAR(255) NOT NULL,\n" +
                "  nachname VARCHAR(255) NOT NULL,\n" +
                "  plz VARCHAR(10) NOT NULL\n" +
                ")");

        stmt.execute("INSERT INTO kunde (vorname, nachname, plz) VALUES ('Eva', 'Müller', '1010')");
        stmt.execute("INSERT INTO kunde (vorname, nachname, plz) VALUES ('John', 'Smith', '8010')");
        stmt.execute("INSERT INTO kunde (vorname, nachname, plz) VALUES ('Lukas', 'Berger', '5020')");
        stmt.execute("INSERT INTO kunde (vorname, nachname, plz) VALUES ('Daniel', 'Wagner', '4020')");
        stmt.execute("INSERT INTO kunde (vorname, nachname, plz) VALUES ('Tom', 'Fischer', '1010')");
        stmt.execute("INSERT INTO kunde (vorname, nachname, plz) VALUES ('Alice', 'Schmidt', '6020')");
        stmt.execute("INSERT INTO kunde (vorname, nachname, plz) VALUES ('Bob', 'Bauer', '1010')");
        stmt.execute("INSERT INTO kunde (vorname, nachname, plz) VALUES ('Clara', 'Huber', '8010')");
        stmt.execute("INSERT INTO kunde (vorname, nachname, plz) VALUES ('Maria', 'Schneider', '3100')");
        stmt.execute("INSERT INTO kunde (vorname, nachname, plz) VALUES ('Bob', 'Weber', '5020')");
        stmt.execute("INSERT INTO kunde (vorname, nachname, plz) VALUES ('Anna', 'Gruber', '2345')");
        stmt.execute("INSERT INTO kunde (vorname, nachname, plz) VALUES ('Hanna', 'Koch', '8010')");


    }
}
