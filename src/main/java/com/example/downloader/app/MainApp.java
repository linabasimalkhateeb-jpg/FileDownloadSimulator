package com.example.downloader.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/downloader/view/main-view.fxml"));
        Scene scene = new Scene(loader.load(), 650, 430);
        scene.getStylesheets().add(getClass().getResource("/com/example/downloader/style/style.css").toExternalForm());
        stage.setTitle("File Download Simulator");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
