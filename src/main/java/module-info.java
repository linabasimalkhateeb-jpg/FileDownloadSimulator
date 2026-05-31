module com.example.downloader {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.downloader.controller to javafx.fxml;
    exports com.example.downloader.app;
}
