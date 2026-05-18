package dao;

import model.Livraison;
import utils.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LivraisonDAOImpl implements LivraisonDAO {

    @Override
    public void addLivraison(Livraison livraison) {
        String sql = "INSERT INTO livraison(produit, date_livraison, statut) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, livraison.getProduit());
            ps.setDate(2, Date.valueOf(livraison.getDateLivraison()));
            ps.setString(3, livraison.getStatut());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Récupère toutes les livraisons depuis la BDD,
     * applique la logique automatique (>= 3 jours → "Livrable"),
     * et persiste les changements de statut si nécessaire.
     */
    @Override
    public List<Livraison> getAllLivraisons() {
        List<Livraison> list = new ArrayList<>();
        String sql = "SELECT * FROM livraison";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                LocalDate date = rs.getDate("date_livraison").toLocalDate();

                Livraison l = new Livraison(
                        rs.getInt("id"),
                        rs.getString("produit"),
                        date,
                        rs.getString("statut")
                );

                // ── Logique automatique : si >= 3 jours et pas encore "Livrable", on met à jour
                boolean changed = l.updateStatut();
                if (changed) {
                    updateStatut(l.getId(), l.getStatut());
                }

                list.add(l);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ── Mise à jour manuelle ou automatique du statut
    @Override
    public void updateStatut(int id, String statut) {
        String sql = "UPDATE livraison SET statut=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, statut);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ── Supprimer une livraison
    @Override
    public void deleteLivraison(int id) {
        String sql = "DELETE FROM livraison WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
