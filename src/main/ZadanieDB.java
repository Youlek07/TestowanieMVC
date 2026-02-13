package main;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ZadanieDB implements ZadanieRepository {

    private final String url = "jdbc:sqlite:baza.db";

    public ZadanieDB() {
        utworzTabele();
    }

    private void utworzTabele() {
        String sql = """
                CREATE TABLE IF NOT EXISTS zadania (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    tresc TEXT NOT NULL,
                    wykonane INTEGER NOT NULL DEFAULT 0);
                """;

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void dodajZadanie(String tresc) {
        String sql = "INSERT INTO zadania(tresc) VALUES(?)";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tresc);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Błąd zapisu do bazy", e);
        }
    }

    public void usunZadanie(int id) {
        String sql = "DELETE FROM zadania WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Błąd usuwania z bazy", e);
        }
    }

    public void ustawWykonane(int id, boolean wykonane) {
        String sql = "UPDATE zadania SET wykonane = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, wykonane ? 1 : 0);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Błąd aktualizacji", e);
        }
    }

    public List<Zadanie> pobierzWszystkie() {
        List<Zadanie> lista = new ArrayList<>();
        String sql = "SELECT * FROM zadania";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Zadanie(rs.getInt("id"), rs.getString("tresc"),rs.getInt("wykonane") == 1));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Błąd odczytu", e);
        }

        return lista;
    }
}
