package dao;

import model.Livraison;
import java.util.List;

public interface LivraisonDAO {

    void addLivraison(Livraison livraison);

    List<Livraison> getAllLivraisons();

    void updateStatut(int id, String statut);

    void deleteLivraison(int id);
}
