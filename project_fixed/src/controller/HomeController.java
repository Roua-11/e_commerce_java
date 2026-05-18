package controller;

import app.MainApp;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class HomeController {

    @FXML private Button btnDashboard;
    @FXML private Button btnProducts;
    @FXML private Button btnPayments;

    @FXML
    void goToDashboard() {
        Stage stage = (Stage) btnDashboard.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/dashboard.fxml");
    }

    @FXML
    void goToProducts() {
        Stage stage = (Stage) btnProducts.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/product.fxml");
    }

    @FXML
    void goToPayments() {
        Stage stage = (Stage) btnPayments.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/payment.fxml");
    }

    @FXML
    void logout() {
        Stage stage = (Stage) btnDashboard.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/login.fxml");
    }
}
