package model;

import java.time.LocalDate;

public class Payment {

    private int id;
    private double montant;
    private String methode;
    private String statut;
    private LocalDate datePaiement;

    public Payment() {}

    public Payment(double montant, String methode, String statut, LocalDate datePaiement) {
        this.montant       = montant;
        this.methode       = methode;
        this.statut        = statut;
        this.datePaiement  = datePaiement;
    }

    public Payment(int id, double montant, String methode, String statut, LocalDate datePaiement) {
        this.id            = id;
        this.montant       = montant;
        this.methode       = methode;
        this.statut        = statut;
        this.datePaiement  = datePaiement;
    }


    public int getId()                        { return id; }
    public void setId(int id)                 { this.id = id; }

    public double getMontant()                { return montant; }
    public void setMontant(double montant)    { this.montant = montant; }

    public String getMethode()                { return methode; }
    public void setMethode(String methode)    { this.methode = methode; }

    public String getStatut()                 { return statut; }
    public void setStatut(String statut)      { this.statut = statut; }

    public LocalDate getDatePaiement()        { return datePaiement; }
    public void setDatePaiement(LocalDate d)  { this.datePaiement = d; }
}
