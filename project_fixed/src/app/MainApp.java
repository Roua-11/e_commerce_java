package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/view/login.fxml"));
        Scene scene = new Scene(root, 860, 580);
        stage.setScene(scene);
        stage.setTitle("ShopAdmin — E-Commerce Manager");
        stage.setMinWidth(780);
        stage.setMinHeight(520);
        stage.show();
    }

    /**
     Charge une nouvelle page FXML dans la fenêtre existante
     en conservant la taille actuelle du Stage.
     */
    public void loadPage(Stage stage, String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();
            // Conserver les dimensions actuelles
            double w = stage.getScene() != null ? stage.getScene().getWidth()  : 860;
            double h = stage.getScene() != null ? stage.getScene().getHeight() : 580;
            stage.setScene(new Scene(root, w, h));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
