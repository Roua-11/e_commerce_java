package controller;

import app.MainApp;
import dao.LivraisonDAO;
import dao.LivraisonDAOImpl;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Livraison;

import java.time.LocalDate;
import java.util.List;

public class DashboardController {

    @FXML private Label totalLabel;
    @FXML private Label livreeLabel;
    @FXML private Label encoursLabel;
    @FXML private Label livrableLabel;

    @FXML private TableView<Livraison> livraisonTable;
    @FXML private TableColumn<Livraison, Integer>   colId;
    @FXML private TableColumn<Livraison, String>    colProduit;
    @FXML private TableColumn<Livraison, LocalDate> colDate;
    @FXML private TableColumn<Livraison, String>    colStatut;

    @FXML private TextField        produitField;
    @FXML private DatePicker       datePicker;
    @FXML private ComboBox<String> statutCombo;

    private final LivraisonDAO dao = new LivraisonDAOImpl();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colProduit.setCellValueFactory(new PropertyValueFactory<>("produit"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateLivraison"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));

        statutCombo.setItems(FXCollections.observableArrayList("En cours", "Livrable", "Livrée"));
        load();
    }

    private void load() {
        List<Livraison> list = dao.getAllLivraisons();
        livraisonTable.setItems(FXCollections.observableArrayList(list));

        long livree   = list.stream().filter(l -> l.getStatut().equals("Livrée")).count();
        long encours  = list.stream().filter(l -> l.getStatut().equals("En cours")).count();
        long livrable = list.stream().filter(l -> l.getStatut().equals("Livrable")).count();

        totalLabel.setText(String.valueOf(list.size()));
        livreeLabel.setText(String.valueOf(livree));
        encoursLabel.setText(String.valueOf(encours));
        livrableLabel.setText(String.valueOf(livrable));
    }

    @FXML
    void ajouterLivraison() {
        String produit = produitField.getText().trim();
        LocalDate date = datePicker.getValue();

        if (produit.isEmpty() || date == null) {
            showAlert("Veuillez remplir le produit et la date.");
            return;
        }

        dao.addLivraison(new Livraison(produit, date));
        produitField.clear();
        datePicker.setValue(null);
        load();
    }

    @FXML
    void modifierStatut() {
        Livraison selected = livraisonTable.getSelectionModel().getSelectedItem();
        String newStatut   = statutCombo.getValue();

        if (selected == null || newStatut == null) {
            showAlert("Sélectionnez une livraison et un statut.");
            return;
        }

        dao.updateStatut(selected.getId(), newStatut);
        load();
    }

    @FXML
    void supprimerLivraison() {
        Livraison selected = livraisonTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Sélectionnez une livraison à supprimer.");
            return;
        }

        dao.deleteLivraison(selected.getId());
        load();
    }

    @FXML
    void rafraichir() {
        load();
    }



    @FXML
    void goHome() {
        Stage stage = (Stage) livraisonTable.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/home.fxml");
    }

    @FXML
    void goToProducts() {
        Stage stage = (Stage) livraisonTable.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/product.fxml");
    }

    @FXML
    void goToPayments() {
        Stage stage = (Stage) livraisonTable.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/payment.fxml");
    }

    @FXML
    void logout() {
        Stage stage = (Stage) livraisonTable.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/login.fxml");
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Attention");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
