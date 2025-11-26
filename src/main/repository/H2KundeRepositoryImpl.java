package main.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import main.domain.Kunde;

/**
 * H2-basierte Implementierung des {@link KundeRepository}.
 */
public class H2KundeRepositoryImpl implements KundeRepository {

    private final Connection con;

    /**
     * Erzeugt eine neue Repository-Instanz und holt sich eine Connection aus der
     * H2-Utility-Klasse.
     *
     * @throws SQLException wenn die Datenbank-Connection fehlschlägt
     * @throws ClassNotFoundException wenn der JDBC-Treiber nicht gefunden wird
     */
    public H2KundeRepositoryImpl() throws SQLException, ClassNotFoundException {
        this.con = H2DBVerbindung.getConnection();
    }

    /**
     * Aktualisiert einen bestehenden Kunden in der Datenbank.
     *
     * @param entity der zu aktualisierende Kunde
     * @return Optional mit dem aktualisierten Kunden (sofern erfolgreich)
     */
    @Override
    public Optional<Kunde> update(Kunde entity) {
        String sql = "UPDATE kunde SET vorname = ?, nachname = ?, plz = ? WHERE id = ?";
        try (PreparedStatement preparedStatement = con.prepareStatement(sql)) {
            preparedStatement.setString(1, entity.getVorname());
            preparedStatement.setString(2, entity.getNachname());
            preparedStatement.setString(3, entity.getPlz());
            preparedStatement.setLong(4, entity.getId());

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows > 0) {
                return this.getById(entity.getId());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    /**
     * Löscht den Kunden mit der gegebenen ID aus der Datenbank.
     *
     * @param id ID des zu löschenden Kunden
     * @return true, wenn der Kunde gelöscht wurde, sonst false
     */
    @Override
    public boolean delete(Long id) {
        String sql = "DELETE FROM kunde WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Liefert den Kunden mit der gegebenen ID.
     *
     * @param id ID des Kunden
     * @return Optional mit dem Kunden oder Optional.empty()
     */
    @Override
    public Optional<Kunde> getById(Long id) {
        String sql = "SELECT id, vorname, nachname, plz FROM kunde WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Kunde(
                            rs.getLong("id"),
                            rs.getString("vorname"),
                            rs.getString("nachname"),
                            rs.getString("plz")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public List<Kunde> getAllByPlz(String plz) {
        List<Kunde> result = new ArrayList<>();
        String sql = "SELECT id, vorname, nachname, plz FROM kunde WHERE plz = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, plz);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(new Kunde(
                            rs.getLong("id"),
                            rs.getString("vorname"),
                            rs.getString("nachname"),
                            rs.getString("plz")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

}
