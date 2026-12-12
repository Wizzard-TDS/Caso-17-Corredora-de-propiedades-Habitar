package cl.habitar;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        Parent vista = FXMLLoader.load(getClass().getResource("/cl/habitar/principal.fxml"));
        stage.setTitle("Corredora Habitar");
        stage.setScene(new Scene(vista));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
