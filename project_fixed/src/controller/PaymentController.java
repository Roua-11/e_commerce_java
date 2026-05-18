package controller;

import app.MainApp;
import dao.PaymentDAO;
import dao.PaymentDAOImpl;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Payment;

import java.time.LocalDate;

public class PaymentController {

    @FXML private TableView<Payment>              paymentTable;
    @FXML private TableColumn<Payment, Integer>   colId;
    @FXML private TableColumn<Payment, Double>    colMontant;
    @FXML private TableColumn<Payment, String>    colMethode;
    @FXML private TableColumn<Payment, String>    colStatut;
    @FXML private TableColumn<Payment, LocalDate> colDate;

    @FXML private TextField        montantField;
    @FXML private ComboBox<String> methodeCombo;
    @FXML private ComboBox<String> statutCombo;
    @FXML private DatePicker       datePicker;

    private final PaymentDAO dao = new PaymentDAOImpl();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMontant.setCellValueFactory(new PropertyValueFactory<>("montant"));
        colMethode.setCellValueFactory(new PropertyValueFactory<>("methode"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("datePaiement"));

        methodeCombo.setItems(FXCollections.observableArrayList("Carte", "Espèces", "Virement", "Chèque"));
        statutCombo.setItems(FXCollections.observableArrayList("En attente", "Validé", "Refusé"));

        // Pré-remplir le formulaire au clic sur une ligne
        paymentTable.getSelectionModel().selectedItemProperty().addListener(
            (obs, old, sel) -> {
                if (sel != null) {
                    montantField.setText(String.valueOf(sel.getMontant()));
                    methodeCombo.setValue(sel.getMethode());
                    statutCombo.setValue(sel.getStatut());
                    datePicker.setValue(sel.getDatePaiement());
                }
            }
        );

        load();
    }

    private void load() {
        paymentTable.setItems(FXCollections.observableArrayList(dao.getAllPayments()));
    }

    @FXML
    void addPayment() {
        try {
            double    montant = Double.parseDouble(montantField.getText().trim());
            String    methode = methodeCombo.getValue();
            LocalDate date    = datePicker.getValue();

            if (methode == null || date == null) {
                showAlert("Veuillez remplir tous les champs.");
                return;
            }

            dao.addPayment(new Payment(montant, methode, "En attente", date));
            clearFields();
            load();
        } catch (NumberFormatException e) {
            showAlert("Le montant doit être un nombre valide.");
        }
    }

    @FXML
    void updateStatut() {
        Payment sel    = paymentTable.getSelectionModel().getSelectedItem();
        String  statut = statutCombo.getValue();

        if (sel == null || statut == null) {
            showAlert("Sélectionnez un paiement et un statut.");
            return;
        }
        dao.updateStatut(sel.getId(), statut);
        load();
    }

    @FXML
    void deletePayment() {
        Payment sel = paymentTable.getSelectionModel().getSelectedItem();
        if (sel == null) {
            showAlert("Sélectionnez un paiement à supprimer.");
            return;
        }
        dao.deletePayment(sel.getId());
        load();
    }


    @FXML
    void goHome() {
        Stage stage = (Stage) montantField.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/home.fxml");
    }

    @FXML
    void goToDashboard() {
        Stage stage = (Stage) montantField.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/dashboard.fxml");
    }

    @FXML
    void goToProducts() {
        Stage stage = (Stage) montantField.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/product.fxml");
    }

    @FXML
    void logout() {
        Stage stage = (Stage) montantField.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/login.fxml");
    }

    private void clearFields() {
        montantField.clear();
        methodeCombo.setValue(null);
        statutCombo.setValue(null);
        datePicker.setValue(null);
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Paiements");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
