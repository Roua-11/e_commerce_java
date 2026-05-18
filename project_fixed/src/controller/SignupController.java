package controller;

import app.MainApp;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class SignupController {

    // ── Champs liés au signup.fxml
    @FXML private TextField usernameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;

    // ── Controller métier partagé
    private final AuthController authController = new AuthController();

    /**
      Action du bouton "S'inscrire".
     Appelle AuthController.register() qui vérifie si le username existe déjà
      avant d'insérer en BDD via UserDAOImpl.
     */
    @FXML
    void signup() {
        String username = usernameField.getText().trim();
        String pwd      = passwordField.getText().trim();

        if (username.isEmpty() || pwd.isEmpty()) {
            showAlert("Veuillez remplir au minimum le nom et le mot de passe.");
            return;
        }

        boolean success = authController.register(username, pwd);

        if (success) {
            showInfo("Compte créé avec succès ! Vous pouvez maintenant vous connecter.");
            // ── Redirection vers login après inscription réussie
            Stage stage = (Stage) usernameField.getScene().getWindow();
            new MainApp().loadPage(stage, "/view/login.fxml");
        } else {
            showAlert("Ce nom d'utilisateur est déjà pris. Choisissez-en un autre.");
        }
    }

    /** Action du lien "Déjà un compte ?" → retour à login.fxml. */
    @FXML
    void goToLogin() {
        // ── Récupération du Stage via un champ @FXML
        Stage stage = (Stage) usernameField.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/login.fxml");
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Inscription");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void showInfo(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Inscription");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
