# ANGABE — JDBC‑Prüfungsaufgabe

## Kurzbeschreibung

Dieses Repository enthält ein kleines JDBC‑Beispiel mit einer `Ueberweisung`‑Entität und einer H2‑Datenbank. Ziel der Prüfungsaufgabe ist es, das Projekt in einen fehlerfreien, getesteten Zustand zu bringen, fehlende bzw. fehlerhafte Implementierungen zu korrigieren und automatisierte Tests zu ergänzen.

- Projekt lokal kompilieren und Baufehler beheben.
- Fehlerhafte/fehlende Methoden implementieren (Repository, Domain‑Klassen).
- PreparedStatements verwenden.

Die Spaltennamen der Tabelle finden sich in schema.sql im Package resources.db.

## Aufgaben

- [ ] Projekt kompilierbar machen (javac).  
- [ ] Klasse `Ueberweisung` verbessern. Der Konstruktor darf nicht verändert werden. 
- [ ] Klasse `UeberweisungRepository` generisch und methodisch korrigieren (siehe "xy" -> Typen anpassen).  
- [ ] Klasse `H2UeberweisungRepositoryImpl`: Fehlende Methode vom Interface implementieren.
- [ ] Klasse `H2UeberweisungRepositoryImpl`: `delete` implementieren.
- [ ] Klasse `H2UeberweisungRepositoryImpl`: `getByAbsender` implementieren.
- [ ] Klasse `H2UeberweisungRepositoryImpl`: `getById` verbessern.
- [ ] Klasse `Main`: `testUpdate` implementieren.  

## Bonusaufgaben (optional)
- [ ] INSERT implementieren.
- [ ] GETALL implementieren.

 