package org.example.appxarxaacabada;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader =
                new FXMLLoader(MainApp.class.getResource("main_view.fxml"));

        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Xarxallibres Lite");
        stage.setScene(scene);
        stage.show();
    }
}