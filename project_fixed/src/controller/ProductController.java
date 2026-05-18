package controller;

import app.MainApp;
import dao.ProductDAO;
import dao.ProductDAOImpl;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Product;

public class ProductController {

    @FXML private TableView<Product> productTable;
    @FXML private TableColumn<Product, Integer> colId;
    @FXML private TableColumn<Product, String> colName;
    @FXML private TableColumn<Product, Double> colPrice;
    @FXML private TableColumn<Product, Integer> colQuantity;

    @FXML private TextField nameField;
    @FXML private TextField priceField;
    @FXML private TextField quantityField;
    @FXML private TextField searchField;

    private final ProductDAO dao = new ProductDAOImpl();

    @FXML
    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        productTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, old, selected) -> {
                    if (selected != null) {
                        nameField.setText(selected.getName());
                        priceField.setText(String.valueOf(selected.getPrice()));
                        quantityField.setText(String.valueOf(selected.getQuantity()));
                    }
                }
        );

        load();
    }


    private void load() {
        productTable.setItems(
                FXCollections.observableArrayList(dao.getAllProducts())
        );
    }

    //  Ajouter
    @FXML
    void addProduct() {
        try {
            Product p = new Product(
                    nameField.getText().trim(),
                    Double.parseDouble(priceField.getText().trim()),
                    Integer.parseInt(quantityField.getText().trim())
            );
            dao.addProduct(p);
            clearFields();
            load();
        } catch (NumberFormatException e) {
            showAlert("Prix et quantité doivent être des nombres valides.");
        }
    }

    //Modifier
    @FXML
    void updateProduct() {
        Product selected = productTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Sélectionnez un produit à modifier.");
            return;
        }

        try {
            selected.setName(nameField.getText().trim());
            selected.setPrice(Double.parseDouble(priceField.getText().trim()));
            selected.setQuantity(Integer.parseInt(quantityField.getText().trim()));
            dao.updateProduct(selected);
            clearFields();
            load();
        } catch (NumberFormatException e) {
            showAlert("Prix et quantité doivent être des nombres valides.");
        }
    }

    // Supprimer
    @FXML
    void deleteProduct() {
        Product selected = productTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Sélectionnez un produit à supprimer.");
            return;
        }

        dao.deleteProduct(selected.getId());
        clearFields();
        load();
    }

    //RECHERCHE PAR NOM
    @FXML
    void getProductById(ActionEvent event) {

        String name = searchField.getText().trim();

        if (name.isEmpty()) {
            showAlert("ajouter  le nom de produit.");
            return;
        }

        Product p = dao.getProductById(name);

        if (p != null) {
            productTable.setItems(FXCollections.observableArrayList(p));
        } else {
            productTable.setItems(FXCollections.observableArrayList());
        }
    }


    @FXML
    void goHome() {
        Stage stage = (Stage) nameField.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/home.fxml");
    }

    @FXML
    void goToDashboard() {
        Stage stage = (Stage) nameField.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/dashboard.fxml");
    }

    @FXML
    void goToPayments() {
        Stage stage = (Stage) nameField.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/payment.fxml");
    }

    @FXML
    void logout() {
        Stage stage = (Stage) nameField.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/login.fxml");
    }


    private void clearFields() {
        nameField.clear();
        priceField.clear();
        quantityField.clear();
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Produits");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}