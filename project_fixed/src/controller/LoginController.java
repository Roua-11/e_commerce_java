package controller;

import app.MainApp;
import dao.UserDAOImpl;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.User;

public class LoginController {

    @FXML private TextField email;
    @FXML private PasswordField password;

    // ── AuthController contient la logique login/register
    private final AuthController authController = new AuthController();

    /**
      Action du bouton "Se connecter".
      Vérifie les identifiants via AuthController → UserDAOImpl → BDD.
      Si OK → redirige vers home.fxml, sinon affiche une alerte.
     */
    @FXML
    void login() {
        String username = email.getText().trim();
        String pwd      = password.getText().trim();

        if (username.isEmpty() || pwd.isEmpty()) {
            showAlert("Veuillez remplir tous les champs.");
            return;
        }

        // Appel au controller métier qui interroge la BDD
        User user = authController.login(username, pwd);

        if (user != null) {
            //Connexion réussie → redirection vers la page principale
            Stage stage = (Stage) email.getScene().getWindow();
            new MainApp().loadPage(stage, "/view/home.fxml");
        } else {
            //Identifiants incorrects
            showAlert("Nom d'utilisateur ou mot de passe incorrect.");
        }
    }

    /** Action du lien "Créer un compte" → redirection vers signup.fxml. */
    @FXML
    void goToSignup() {
        Stage stage = (Stage) email.getScene().getWindow();
        new MainApp().loadPage(stage, "/view/signup.fxml");
    }

    // ── Afficher une alerte d'erreur simple
    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Connexion");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
