package com.example.downloader.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

public class MainController {

    @FXML
    private ProgressBar fileOneProgress;

    @FXML
    private ProgressBar fileTwoProgress;

    @FXML
    private ProgressBar fileThreeProgress;

    @FXML
    private Label fileOneStatus;

    @FXML
    private Label fileTwoStatus;

    @FXML
    private Label fileThreeStatus;

    @FXML
    private Button startButton;

    @FXML
    private Button resetButton;

    @FXML
    private void startDownloads() {
        startButton.setDisable(true);
        resetButton.setDisable(true);

        downloadFile("File 1", fileOneProgress, fileOneStatus, 70);
        downloadFile("File 2", fileTwoProgress, fileTwoStatus, 95);
        downloadFile("File 3", fileThreeProgress, fileThreeStatus, 120);
    }

    @FXML
    private void resetDownloads() {
        fileOneProgress.setProgress(0);
        fileTwoProgress.setProgress(0);
        fileThreeProgress.setProgress(0);
        fileOneStatus.setText("Waiting");
        fileTwoStatus.setText("Waiting");
        fileThreeStatus.setText("Waiting");
        startButton.setDisable(false);
    }

    private void downloadFile(String fileName, ProgressBar progressBar, Label statusLabel, int delay) {
        Thread thread = new Thread(() -> {
            for (int i = 1; i <= 100; i++) {
                int progressValue = i;
                Platform.runLater(() -> {
                    progressBar.setProgress(progressValue / 100.0);
                    statusLabel.setText(progressValue + "%");
                });

                try {
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    Platform.runLater(() -> statusLabel.setText("Stopped"));
                    return;
                }
            }

            Platform.runLater(() -> {
                statusLabel.setText("Completed");
                checkAllCompleted();
            });
        });

        thread.setName(fileName + " Thread");
        thread.start();
    }

    private void checkAllCompleted() {
        boolean allDone = fileOneProgress.getProgress() >= 1
                && fileTwoProgress.getProgress() >= 1
                && fileThreeProgress.getProgress() >= 1;

        if (allDone) {
            resetButton.setDisable(false);
        }
    }
}
