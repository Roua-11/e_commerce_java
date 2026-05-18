package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Livraison {

    private int id;
    private String produit;
    private LocalDate dateLivraison;
    private String statut;

    public Livraison() {}


    public Livraison(int id, String produit, LocalDate dateLivraison, String statut) {
        this.id = id;
        this.produit = produit;
        this.dateLivraison = dateLivraison;
        this.statut = statut;
    }


    public Livraison(String produit, LocalDate dateLivraison) {
        this.produit = produit;
        this.dateLivraison = dateLivraison;
        this.statut = "En cours";
    }

    /**
     Vérifie si la date de livraison dépasse 3 jours.
     Si oui, le statut passe automatiquement à "Livrable".
     Retourne true si le statut a changé (pour que le DAO puisse persister la MAJ).
     */
    public boolean updateStatut() {
        if (statut.equals("Livrée")) return false; // déjà terminé, on ne change pas

        long diff = ChronoUnit.DAYS.between(dateLivraison, LocalDate.now());

        if (diff >= 3 && !statut.equals("Livrable")) {
            statut = "Livrable";
            return true; // statut modifié → à sauvegarder en BDD
        }
        return false;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getProduit() { return produit; }
    public void setProduit(String produit) { this.produit = produit; }

    public LocalDate getDateLivraison() { return dateLivraison; }
    public void setDateLivraison(LocalDate dateLivraison) { this.dateLivraison = dateLivraison; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}
