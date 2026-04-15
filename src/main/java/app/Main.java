package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/billing.fxml"));
        Scene scene = new Scene(loader.load(), 500, 350);
        stage.setScene(scene);
        stage.setTitle("Billing Software");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}